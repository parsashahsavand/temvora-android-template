package com.tempelat.template.presentation.components.webview_C

import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.webkit.WebView
import androidx.browser.customtabs.CustomTabsIntent
import org.json.JSONObject

class WebViewHealthWatchdog(
    private val webView: WebView
) {
    private data class HealthSnapshot(
        val activity: Long,
        val mutations: Long,
        val frames: Long,
        val hidden: Boolean,
        val readyState: String,
        val href: String
    )

    private var lastSnapshot: HealthSnapshot? = null
    private var previousSnapshot: HealthSnapshot? = null
    private var unchangedCycles = 0

    private companion object {
        const val HEARTBEAT_INTERVAL = 2_000L
        const val HEARTBEAT_TIMEOUT = 8_000L
        const val MAX_UNCHANGED_CYCLES = 4
    }

    private fun injectHealthMonitor() {
        webView.evaluateJavascript(
            """
        (function () {

            if (window.__wvHealthInstalled) {
                return;
            }

            if (!document.documentElement) {
                return;
            }

            window.__wvHealthInstalled = true;

            window.__wvHealth = {
                lastActivity: Date.now(),
                mutations: 0,
                frames: 0
            };

            const update = function () {
                window.__wvHealth.lastActivity = Date.now();
            };

            try {

                new MutationObserver(function () {
                    window.__wvHealth.mutations++;
                    update();
                }).observe(document.documentElement, {
                    subtree: true,
                    childList: true,
                    attributes: true,
                    characterData: true
                });
            } catch (e) {
            }
            function frameLoop() {
                window.__wvHealth.frames++;
                update();
                requestAnimationFrame(frameLoop);
            }
            requestAnimationFrame(frameLoop);
            document.addEventListener("visibilitychange", update, true);
            window.addEventListener("focus", update, true);
            window.addEventListener("blur", update, true);
            window.addEventListener("pageshow", update, true);
            window.addEventListener("pagehide", update, true);
            window.addEventListener("popstate", update, true);
            window.addEventListener("hashchange", update, true);
            window.addEventListener("click", update, true);
            window.addEventListener("touchstart", update, true);
            window.addEventListener("keydown", update, true);
            window.addEventListener("scroll", update, true);
            window.addEventListener("resize", update, true);
        })();
        """.trimIndent(),
            null
        )
    }

    private val timeoutRunnable = object : Runnable {
        override fun run() {
            if (!monitoring) { return }

            val now = System.currentTimeMillis()

            if (now - lastHeartbeat >= HEARTBEAT_TIMEOUT) {
                openInCustomTabs()
                return
            }

            mainHandler.postDelayed(
                this,
                1000L
            )
        }
    }

    @Volatile
    private var lastHeartbeat = 0L
    private val heartbeatRunnable = object : Runnable {
        override fun run() {
            if (!monitoring) { return }
            webView.evaluateJavascript(
                """
    (function () {
        if (!window.__wvHealth) {
            return null;
        }
        return JSON.stringify({
            activity: window.__wvHealth.lastActivity,
            mutations: window.__wvHealth.mutations,
            frames: window.__wvHealth.frames,
            hidden: document.hidden,
            readyState: document.readyState,
            href: location.href
        });
    })();
    """.trimIndent()
            ) { result ->
                if (!monitoring) {
                    return@evaluateJavascript
                }
                if (result.isNullOrBlank() || result == "null") {
                    return@evaluateJavascript
                }

                lastHeartbeat = System.currentTimeMillis()

                try {
                    val json = JSONObject(
                        result.removeSurrounding("\"")
                            .replace("\\\"", "\"")
                            .replace("\\\\", "\\")
                    )

                    val snapshot = HealthSnapshot(
                        activity = json.optLong("activity"),
                        mutations = json.optLong("mutations"),
                        frames = json.optLong("frames"),
                        hidden = json.optBoolean("hidden"),
                        readyState = json.optString("readyState"),
                        href = json.optString("href")
                    )

                    lastSnapshot = snapshot
                    val previous = previousSnapshot

                    if (previous != null) {
                        val unchanged =
                            previous.activity == snapshot.activity &&
                                    previous.mutations == snapshot.mutations &&
                                    previous.frames == snapshot.frames &&
                                    previous.readyState == snapshot.readyState &&
                                    previous.href == snapshot.href

                        if (unchanged) {
                            unchangedCycles++
                        } else {
                            unchangedCycles = 0
                        }
                        if (
                            unchangedCycles >= MAX_UNCHANGED_CYCLES &&
                            !snapshot.hidden &&
                            snapshot.readyState == "complete"
                        ) {
                            openInCustomTabs()
                            return@evaluateJavascript
                        }
                    }
                    previousSnapshot = snapshot
                } catch (_: Exception) {
                }
            }

            mainHandler.postDelayed(
                this,
                HEARTBEAT_INTERVAL
            )
        }
    }
    private val mainHandler = Handler(Looper.getMainLooper())

    @Volatile
    private var monitoring = false

    @Volatile
    private var fallbackTriggered = false

    fun start() {
        stop()

        monitoring = true
        injectHealthMonitor()
        fallbackTriggered = false

        lastHeartbeat = System.currentTimeMillis()
        previousSnapshot = null
        lastSnapshot = null
        unchangedCycles = 0
        mainHandler.post(heartbeatRunnable)

        mainHandler.post(timeoutRunnable)
    }

    fun stop() {
        monitoring = false
        previousSnapshot = null
        lastSnapshot = null
        unchangedCycles = 0
        mainHandler.removeCallbacks(
            heartbeatRunnable
        )
        mainHandler.removeCallbacks(
            timeoutRunnable
        )
    }

    fun destroy() {
        stop()
    }

    internal fun openInCustomTabs() {
        if (fallbackTriggered) { return }
        fallbackTriggered = true
        val url = webView.url ?: return
        stop()
        webView.stopLoading()
        CustomTabsIntent.Builder()
            .build()
            .launchUrl(
                webView.context,
                Uri.parse(url)
            )
    }
}