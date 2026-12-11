package com.tempelat.template.data.config

import com.tempelat.template.domain.model.BusinessInfo

object AppConfig {
    // Website
    const val BASE_URL = BusinessInfo.website
    // WebView
    const val USER_AGENT_SUFFIX = " Tempelat"
    const val ENABLE_JAVASCRIPT = true
    const val ENABLE_DOM_STORAGE = true
    const val ENABLE_DATABASE = true
    const val ENABLE_FILE_ACCESS = true
    const val ENABLE_CONTENT_ACCESS = true
    const val ENABLE_CACHE = true
    const val ENABLE_ZOOM = false
    const val ENABLE_MULTI_WINDOW = false
    const val ENABLE_MEDIA_PLAYBACK_WITHOUT_GESTURE = true
    const val ENABLE_MIXED_CONTENT = true
    const val ENABLE_THIRD_PARTY_COOKIES = true
    const val ENABLE_PULL_TO_REFRESH = false
    const val ENABLE_HORIZONTAL_SCROLL = false
    const val ENABLE_VERTICAL_SCROLL = false
    const val ENABLE_DEBUGGING = false
    // Upload & Download
    const val ENABLE_FILE_UPLOAD = true
    const val ENABLE_FILE_DOWNLOAD = true
    // UI
    const val SHOW_LOADING = true
    const val SHOW_PROGRESS = true
    const val SHOW_ERROR_PAGE = true
    // Security
    const val ALLOW_HTTP = false
    const val ALLOW_SSL_ERROR = false
    // Refresh
    const val PULL_REFRESH_DISTANCE = 120
    // External Apps
    const val ENABLE_TEL = true
    const val ENABLE_SMS = true
    const val ENABLE_EMAIL = true
    const val ENABLE_GEO = true
    const val ENABLE_INTENT = true
    // Developer
    const val LOG_WEB_EVENTS = false
}