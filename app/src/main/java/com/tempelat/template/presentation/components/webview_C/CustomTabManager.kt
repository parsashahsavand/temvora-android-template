package com.tempelat.template.presentation.components.webview_C

import android.content.Context
import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import androidx.browser.customtabs.CustomTabsIntent.COLOR_SCHEME_SYSTEM

object CustomTabManager {
    fun open(
        context: Context,
        url: String
    ) {
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .setUrlBarHidingEnabled(true)
            .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
            .setColorScheme(COLOR_SCHEME_SYSTEM)
            .build()

        customTabsIntent.launchUrl(
            context,
            Uri.parse(url)
        )
    }
}