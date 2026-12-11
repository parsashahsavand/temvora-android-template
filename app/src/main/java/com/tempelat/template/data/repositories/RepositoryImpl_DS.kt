package com.tempelat.template.data.repositories

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.example.jade.data.datastore.PreferencesKeys
import com.tempelat.template.domain.repositories.Repository_DS
import com.tempelat.template.presentation.components.setting_C.ThemeMode
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RepositoryImpl_DS @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : Repository_DS {
    override val themeModeFlow: Flow<ThemeMode> =
        dataStore.data.map { preferences ->
            ThemeMode.valueOf(
                preferences[PreferencesKeys.THEME_MODE]
                    ?: ThemeMode.SYSTEM.name
            )
        }

    override suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.THEME_MODE] = mode.name
        }
    }
}