package com.tempelat.template.presentation.screens.home

sealed interface HomeEvent {
    data class Loading(
        val value: Boolean
    ) : HomeEvent

    data class Progress(
        val value: Int
    ) : HomeEvent

    data class Title(
        val value: String
    ) : HomeEvent

    data class UrlChanged(
        val value: String
    ) : HomeEvent

    data class Error(
        val value: String?
    ) : HomeEvent

    data object Refresh : HomeEvent
}