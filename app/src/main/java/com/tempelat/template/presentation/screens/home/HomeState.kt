package com.tempelat.template.presentation.screens.home

import com.tempelat.template.data.config.AppConfig

data class HomeState(
    val isLoading: Boolean = true,
    val progress: Int = 0,
    val pageTitle: String = "",
    val currentUrl: String = AppConfig.BASE_URL,
    val error: String? = null
)