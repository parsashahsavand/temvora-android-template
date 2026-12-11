package com.tempelat.template.presentation.screens.home

import android.webkit.WebView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.tempelat.template.data.config.AppConfig
import com.tempelat.template.domain.model.BusinessInfo
import com.tempelat.template.presentation.components.bottom_navigation_C.TemplateFab
import com.tempelat.template.presentation.components.dialoges.SecureBrowserDialog
import com.tempelat.template.presentation.components.dialoges.SessionResumeDialog
import com.tempelat.template.presentation.components.HomeHeader
import com.tempelat.template.presentation.components.HomeHeaderConfig
import com.tempelat.template.presentation.components.webview_C.AppWebView
import com.tempelat.template.presentation.components.webview_C.CustomTabManager
import com.tempelat.template.presentation.components.webview_C.LoadingView
import com.tempelat.template.presentation.screens.offline.Offline
import com.tempelat.template.presentation.utils.rememberNetworkState
import kotlinx.coroutines.delay

@Composable
fun Home(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: Home_ViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isConnected by rememberNetworkState()
    val context = LocalContext.current

    // دیالوگ ها
    var showSecurityDialog by remember { mutableStateOf(false) }
    var pendingUrl by remember { mutableStateOf("") }
    var showResumeDialog by rememberSaveable { mutableStateOf(false) }
    var waitingForCustomTabResult by rememberSaveable { mutableStateOf(false) }

    //وب ویو
    var webView by remember { mutableStateOf<WebView?>(null) }
    var canGoBack by remember { mutableStateOf(false) }
    var collapsed by remember { mutableStateOf(false) }

    val headerConfig = remember {
        HomeHeaderConfig(
            businessName = BusinessInfo.businessName,
            subtitle = BusinessInfo.slogan,
            logo = BusinessInfo.logo
        )
    }

    LaunchedEffect(isConnected, webView) {
        if (!isConnected && webView != null) {
            delay(200)
            viewModel.onEvent(HomeEvent.Refresh)
            webView?.reload()
        }
    }

//    LaunchedEffect(isConnected) {
//        if (isConnected) {
//            viewModel.onEvent(HomeEvent.Refresh)
//            webView?.loadUrl(AppConfig.BASE_URL)
//        }
//    }

    LifecycleResumeEffect(Unit) {
        if (waitingForCustomTabResult) {
            waitingForCustomTabResult = false
            showResumeDialog = true
        }
        onPauseOrDispose { }
    }

    val showOffline = !isConnected || state.error != null

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        HomeHeader(
            config = headerConfig,
            canGoBack = canGoBack,
            collapsed = collapsed,
            onBackClick = {
                webView?.goBack()
                canGoBack = webView?.canGoBack() == true
            },
            onRefreshClick = {
                viewModel.onEvent(HomeEvent.Refresh)
                webView?.reload()
            }
        )

        Box(
            modifier = Modifier.weight(1f)
        ) {

            AppWebView(
                modifier = Modifier.fillMaxSize(),
                viewModel = viewModel,
                onCreated = {
                    webView = it
                },
                onCanGoBackChange = {
                    canGoBack = it
                },
                onCollapsedChange = {
                    collapsed = it
                },
                onOpenCustomTab = { url ->
                    pendingUrl = url
                    showSecurityDialog = true
                }
            )

            if (showOffline) {
                Offline(
                    navController = navController,
                    modifier = Modifier.fillMaxSize(),
                    onRetry = {
                        viewModel.onEvent(HomeEvent.Refresh)
                        webView?.reload()
                    }
                )
            }

            if (AppConfig.SHOW_LOADING && state.isLoading) {
                LoadingView(
                    progress = state.progress
                )
            }

//            if (isConnected) {
//                Box(
//                    modifier = Modifier
//                        .fillMaxSize()
//                ) {
//                    TemplateFab(
//                        modifier = Modifier
//                            .align(Alignment.BottomEnd)
//                            .padding(16.dp),
//                        viewModel = viewModel
//                    )
//                }
//            }
        }
    }

    if (showSecurityDialog) {
        SecureBrowserDialog(
            visible = showSecurityDialog,
            onDismiss = { showSecurityDialog = false },
            onContinue = {
                showSecurityDialog = false
                waitingForCustomTabResult = true
                CustomTabManager.open(
                    context = context,
                    url = pendingUrl
                )
            }
        )
    }

    if (showResumeDialog) {
        SessionResumeDialog(
            visible = showResumeDialog,
            onDismiss = {
                showResumeDialog = false
            }
        )
    }
}