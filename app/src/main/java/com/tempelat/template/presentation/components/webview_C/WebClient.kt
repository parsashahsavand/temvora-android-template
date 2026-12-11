package com.tempelat.template.presentation.components.webview_C

import android.content.Intent
import android.graphics.Bitmap
import android.net.http.SslError
import android.webkit.SslErrorHandler
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import com.tempelat.template.data.config.AppConfig

class AppWebViewClient(
    private val watchdog: WebViewHealthWatchdog,
    private val onLoading: (Boolean) -> Unit = {},
    private val onUrlChanged: (String) -> Unit = {},
    private val onCanGoBackChanged: (Boolean) -> Unit = {},
    private val onError: (String?) -> Unit = {},
    private val onOpenCustomTab: (String) -> Unit = {},
) : WebViewClient() {

    override fun onPageStarted(
        view: WebView?,
        url: String?,
        favicon: Bitmap?
    ) {
        super.onPageStarted(view, url, favicon)
        watchdog.start()
        onError(null)
        onLoading(true)
        url?.let(onUrlChanged)
        view?.let {
            onCanGoBackChanged(it.canGoBack())
        }
    }

    override fun onPageFinished(
        view: WebView?,
        url: String?
    ) {
        super.onPageFinished(view, url)
        watchdog.stop()
        onLoading(false)
        view?.let {
            onCanGoBackChanged(it.canGoBack())
        }
    }

    override fun onReceivedError(
        view: WebView?,
        request: WebResourceRequest?,
        error: WebResourceError?
    ) {
        super.onReceivedError(view, request, error)

        if (request?.isForMainFrame == true) {
            watchdog.stop()
            onLoading(false)
            onError(error?.description?.toString())
        }
    }

    override fun onReceivedHttpError(
        view: WebView?,
        request: WebResourceRequest?,
        errorResponse: WebResourceResponse?
    ) {
        super.onReceivedHttpError(
            view,
            request,
            errorResponse
        )
    }

    override fun onReceivedSslError(
        view: WebView?,
        handler: SslErrorHandler,
        error: SslError
    ) {
        if (AppConfig.ALLOW_SSL_ERROR) {
            handler.proceed()
        } else {
            handler.cancel()
        }
    }

    override fun shouldOverrideUrlLoading(
        view: WebView,
        request: WebResourceRequest
    ): Boolean {

        val uri = request.url
        val context = view.context

        if (uri.scheme == "http" || uri.scheme == "https") {
            if (shouldOpenInCustomTab(uri.toString())) {
                onOpenCustomTab(uri.toString())
                return true
            }
            return false
        }
        return when (uri.scheme?.lowercase()) {
            "tel" -> {
                context.startActivity(Intent(Intent.ACTION_DIAL, uri))
                true
            }
            "mailto" -> {
                context.startActivity(Intent(Intent.ACTION_SENDTO, uri))
                true
            }
            "sms" -> {
                context.startActivity(Intent(Intent.ACTION_SENDTO, uri))
                true
            }
            else -> false
        }
    }

    private fun shouldOpenInCustomTab(url: String): Boolean {
        val lower = url.lowercase()
        return lower.contains("/login") ||
                lower.contains("/signin") ||
                lower.contains("/register") ||
                lower.contains("/account") ||
                lower.contains("/profile") ||
                lower.contains("/checkout") ||
                lower.contains("/payment") ||
                lower.contains("/gateway") ||
                lower.contains("oauth") ||
                lower.contains("auth")
    }
}