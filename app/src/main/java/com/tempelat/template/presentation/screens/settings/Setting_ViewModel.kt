package com.tempelat.template.presentation.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tempelat.template.domain.repositories.Repository_DS
import com.tempelat.template.presentation.components.setting_C.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class Setting_ViewModel @Inject constructor(
    private val repositoryDS: Repository_DS
) : ViewModel() {
    //اسم کاربر
    val themeMode = repositoryDS.themeModeFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ThemeMode.SYSTEM
        )

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            repositoryDS.setThemeMode(mode)
        }
    }
}