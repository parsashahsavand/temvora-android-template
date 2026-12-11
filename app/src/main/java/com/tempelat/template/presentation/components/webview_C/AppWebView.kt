package com.tempelat.template.presentation.components.webview_C

import android.util.Log
import android.view.View
import android.view.ViewTreeObserver
import android.webkit.CookieManager
import android.webkit.WebSettings
import android.webkit.WebView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tempelat.template.data.config.AppConfig
import com.tempelat.template.presentation.screens.home.HomeEvent
import com.tempelat.template.presentation.screens.home.Home_ViewModel

@Composable
fun AppWebView(
    modifier: Modifier = Modifier,
    viewModel: Home_ViewModel,
    onCreated: (WebView) -> Unit = {},
    onCanGoBackChange: (Boolean) -> Unit = {},
    onCollapsedChange: (Boolean) -> Unit = {},
    onOpenCustomTab: (String) -> Unit = {}
) {

    val context = LocalContext.current

    val state by viewModel.state.collectAsStateWithLifecycle()
    val watchdog = remember { mutableStateOf<WebViewHealthWatchdog?>(null) }

    val webView = remember {

        WebView(context).apply {
            watchdog.value = WebViewHealthWatchdog(this)

            settings.apply {
                javaScriptEnabled = AppConfig.ENABLE_JAVASCRIPT
                domStorageEnabled = AppConfig.ENABLE_DOM_STORAGE
                databaseEnabled = AppConfig.ENABLE_DATABASE
                allowFileAccess = AppConfig.ENABLE_FILE_ACCESS
                allowContentAccess = AppConfig.ENABLE_CONTENT_ACCESS
                useWideViewPort = true
                loadWithOverviewMode = true
                builtInZoomControls = AppConfig.ENABLE_ZOOM
                displayZoomControls = false
                setSupportZoom(AppConfig.ENABLE_ZOOM)
                javaScriptCanOpenWindowsAutomatically =
                    AppConfig.ENABLE_MULTI_WINDOW
                setSupportMultipleWindows(
                    AppConfig.ENABLE_MULTI_WINDOW
                )
                mediaPlaybackRequiresUserGesture =
                    !AppConfig.ENABLE_MEDIA_PLAYBACK_WITHOUT_GESTURE
                cacheMode =
                    if (AppConfig.ENABLE_CACHE)
                        WebSettings.LOAD_DEFAULT
                    else
                        WebSettings.LOAD_NO_CACHE

                mixedContentMode =
                    if (AppConfig.ENABLE_MIXED_CONTENT)
                        WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                    else
                        WebSettings.MIXED_CONTENT_NEVER_ALLOW

                userAgentString +=
                    AppConfig.USER_AGENT_SUFFIX
            }

            CookieManager.getInstance().setAcceptCookie(true)

            CookieManager.getInstance()
                .setAcceptThirdPartyCookies(
                    this,
                    AppConfig.ENABLE_THIRD_PARTY_COOKIES
                )

            WebView.setWebContentsDebuggingEnabled(
                AppConfig.ENABLE_DEBUGGING
            )
            isVerticalScrollBarEnabled =
                AppConfig.ENABLE_VERTICAL_SCROLL

            isHorizontalScrollBarEnabled =
                AppConfig.ENABLE_HORIZONTAL_SCROLL

            overScrollMode = View.OVER_SCROLL_NEVER

            scrollBarStyle =
                View.SCROLLBARS_INSIDE_OVERLAY

            webViewClient = AppWebViewClient(
                watchdog = watchdog.value!!,
                onLoading = { viewModel.onEvent(HomeEvent.Loading(it)) },
                onUrlChanged = { viewModel.onEvent(HomeEvent.UrlChanged(it)) },
                onCanGoBackChanged = { onCanGoBackChange(it) },
                onError = { viewModel.onEvent(HomeEvent.Error(it)) },
                onOpenCustomTab = onOpenCustomTab
            )
            webChromeClient = AppWebChromeClient(
                onProgress = {

                    viewModel.onEvent(
                        HomeEvent.Progress(it)
                    )
                    if (it >= 100) {
                        viewModel.onEvent(
                            HomeEvent.Loading(false)
                        )
                    }
                },
                onTitle = {
                    viewModel.onEvent(
                        HomeEvent.Title(it)
                    )
                }
            )
            loadUrl(AppConfig.BASE_URL)
        }
    }

    LaunchedEffect(Unit) {
        onCreated(webView)
    }
    DisposableEffect(webView) {

        val scrollListener =
            ViewTreeObserver.OnScrollChangedListener {

                onCollapsedChange(
                    webView.scrollY > 20
                )

                onCanGoBackChange(
                    webView.canGoBack()
                )
            }

        webView.viewTreeObserver
            .addOnScrollChangedListener(scrollListener)

        onDispose {
            webView.viewTreeObserver
                .removeOnScrollChangedListener(scrollListener)
            watchdog.value?.destroy()
            webView.stopLoading()
            webView.destroy()
        }
    }

    BackHandler(
        enabled = webView.canGoBack()
    ) {
        webView.goBack()
        onCanGoBackChange(
            webView.canGoBack()
        )
    }

    if (AppConfig.ENABLE_PULL_TO_REFRESH) {
        PullRefresh(
            modifier = modifier.fillMaxSize(),
            webView = webView
        )
    } else {
        AndroidView(
            modifier = modifier.fillMaxSize(),
            factory = { webView },
            update = { view ->
                val targetUrl = state.currentUrl

                Log.d("FAB_TEST", "target=$targetUrl current=${view.url}")

                if (targetUrl.isNotBlank() && targetUrl != view.url) {
                    view.loadUrl(targetUrl)
                }
            }
        )
    }
}