package com.miravolabs.notesapp.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

enum class ThemeMode(val value: Int){
    SYSTEM(0),
    LIGHT(1),
    DARK(2);

    companion object{
        fun fromValue(value: Int) : ThemeMode =
            entries.find { it.value == value } ?: SYSTEM
    }
}


@Singleton
class SettingsRepository @Inject constructor( private val dataStore: DataStore<Preferences> ) {
    private companion object {
        val KEY_THEME_MODE = intPreferencesKey("theme_mode")
    }

    val themeModelFlow: Flow<ThemeMode> = dataStore.data
        .catch { exception ->
            if(exception is IOException) emit(emptyPreferences())
            else throw exception
        }
        .map { preferences ->
            ThemeMode.fromValue(preferences[KEY_THEME_MODE] ?: ThemeMode.LIGHT.value)
        }
        .distinctUntilChanged()

    suspend fun setTheme(mode: ThemeMode){
        dataStore.edit { preferences ->
            preferences[KEY_THEME_MODE] = mode.value
        }
    }
}