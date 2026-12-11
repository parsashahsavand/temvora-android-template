package com.tempelat.template.domain.repositories

import com.tempelat.template.presentation.components.setting_C.ThemeMode
import kotlinx.coroutines.flow.Flow

interface Repository_DS {
    //حالت شب و روز
    val themeModeFlow: Flow<ThemeMode>
    suspend fun setThemeMode(mode: ThemeMode)
}