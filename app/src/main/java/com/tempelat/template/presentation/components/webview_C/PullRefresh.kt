package com.tempelat.template.presentation.components.webview_C

import android.webkit.WebView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.tempelat.template.data.config.AppConfig

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PullRefresh(
    modifier: Modifier = Modifier,
    webView: WebView
) {
    if (!AppConfig.ENABLE_PULL_TO_REFRESH) {

        AndroidView(
            modifier = modifier.fillMaxSize(),
            factory = { webView }
        )

        return
    }

    var refreshing by remember {
        mutableStateOf(false)
    }

    val pullRefreshState =
        rememberPullToRefreshState()

    LaunchedEffect(webView.progress) {
        refreshing =
            webView.progress != 100
    }

    PullToRefreshBox(
        modifier = modifier.fillMaxSize(),
        state = pullRefreshState,
        isRefreshing = refreshing,
        onRefresh = {

            refreshing = true

            webView.reload()
        }
    ) {

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { webView }
        )
    }
}