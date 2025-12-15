package com.example.apponlykick.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {

    // Clave para el modo oscuro
    private val darkModeKey = booleanPreferencesKey("dark_mode_enabled")

    // Clave para el token de autenticación
    private val authTokenKey = stringPreferencesKey("auth_token")

    /**
     * Flujo que emite si el modo oscuro está activado o no.
     */
    val isDarkModeEnabled: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[darkModeKey] ?: false
        }

    /**
     * Flujo que emite el token de autenticación guardado, o null si no existe.
     */
    val authToken: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[authTokenKey]
        }

    /**
     * Guarda el estado del modo oscuro.
     */
    suspend fun setDarkMode(isEnabled: Boolean) {
        context.dataStore.edit {
            settings -> settings[darkModeKey] = isEnabled
        }
    }

    /**
     * Guarda el token de autenticación.
     */
    suspend fun saveAuthToken(token: String) {
        context.dataStore.edit {
            settings -> settings[authTokenKey] = token
        }
    }

    /**
     * Borra el token de autenticación (para el logout).
     */
    suspend fun clearAuthToken() {
        context.dataStore.edit {
            settings -> settings.remove(authTokenKey)
        }
    }
}
