package com.tempelat.template.presentation.screens.home

import androidx.lifecycle.ViewModel
import com.tempelat.template.data.config.AppConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@HiltViewModel
class Home_ViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(
        HomeState()
    )
    val state = _state.asStateFlow()

    fun onEvent(
        event: HomeEvent
    ) {
        when (event) {

            is HomeEvent.Loading -> {
                _state.update {
                    it.copy(
                        isLoading = event.value
                    )
                }
            }

            is HomeEvent.Progress -> {
                _state.update {
                    it.copy(
                        progress = event.value
                    )
                }
            }

            is HomeEvent.Title -> {
                _state.update {
                    it.copy(
                        pageTitle = event.value
                    )
                }
            }

            is HomeEvent.UrlChanged -> {
                _state.update {
                    it.copy(
                        currentUrl = event.value
                    )
                }
            }

            is HomeEvent.Error -> {
                _state.update {
                    it.copy(
                        error = event.value,
                        isLoading = false
                    )
                }
            }

            HomeEvent.Refresh -> {
                _state.update {
                    it.copy(
                        isLoading = true,
                        progress = 0,
                        error = null
                    )
                }
            }
        }
    }

    fun openPage(path: String) {
        _state.update {
            it.copy(
                currentUrl = AppConfig.BASE_URL.trimEnd('/') + "/" + path.trimStart('/')
            )
        }
    }

    fun openUrl(url: String) {
        _state.update {
            it.copy(
                currentUrl = url
            )
        }
    }
}