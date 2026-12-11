package com.tempelat.template.presentation.components.webview_C

import android.net.Uri
import android.util.Log
import android.webkit.ConsoleMessage
import android.webkit.GeolocationPermissions
import android.webkit.PermissionRequest
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebView
import com.tempelat.template.data.config.AppConfig

class AppWebChromeClient(
    private val onProgress: (Int) -> Unit = {},
    private val onTitle: (String) -> Unit = {}
) : WebChromeClient() {
    override fun onProgressChanged(
        view: WebView?,
        newProgress: Int
    ) {
        super.onProgressChanged(
            view,
            newProgress
        )

        onProgress(newProgress)
    }
    override fun onReceivedTitle(
        view: WebView?,
        title: String?
    ) {
        super.onReceivedTitle(
            view,
            title
        )

        title?.let(onTitle)
    }

    override fun onConsoleMessage(
        consoleMessage: ConsoleMessage
    ): Boolean {

        if (AppConfig.LOG_WEB_EVENTS) {
            Log.d(
                "WebView",
                consoleMessage.message()
            )
        }

        return true
    }

    override fun onPermissionRequest(
        request: PermissionRequest
    ) {

        request.grant(
            request.resources
        )
    }

    override fun onGeolocationPermissionsShowPrompt(
        origin: String?,
        callback: GeolocationPermissions.Callback?
    ) {

        callback?.invoke(
            origin,
            true,
            false
        )
    }

    override fun onShowFileChooser(
        webView: WebView?,
        filePathCallback: ValueCallback<Array<Uri>>?,
        fileChooserParams: FileChooserParams?
    ): Boolean {

        return false
    }
}