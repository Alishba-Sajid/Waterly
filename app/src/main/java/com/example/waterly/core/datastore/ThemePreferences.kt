 package com.example.waterly.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.waterly.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ThemePreferences(
    private val context: Context
) {

    companion object {
        private val THEME_KEY = stringPreferencesKey("theme_mode")
    }

    val themeMode: Flow<ThemeMode> =
        context.waterlyDataStore.data.map { preferences ->

            val savedTheme = preferences[THEME_KEY]

            runCatching {
                ThemeMode.valueOf(
                    savedTheme ?: ThemeMode.SYSTEM.name
                )
            }.getOrDefault(ThemeMode.SYSTEM)
        }

    suspend fun saveThemeMode(themeMode: ThemeMode) {
        context.waterlyDataStore.edit { preferences ->
            preferences[THEME_KEY] = themeMode.name
        }
    }
}
