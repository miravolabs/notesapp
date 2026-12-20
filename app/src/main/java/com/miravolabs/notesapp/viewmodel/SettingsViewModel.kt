package com.miravolabs.notesapp.viewmodel

import android.app.Application
import android.app.UiModeManager
import android.content.Context
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.miravolabs.notesapp.data.repository.SettingsRepository
import com.miravolabs.notesapp.data.repository.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface MainUiState {
    data object Loading: MainUiState
    data class Success(val themeMode: ThemeMode) : MainUiState
}

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: SettingsRepository,
    application: Application
): AndroidViewModel(application) {

    val uiState: StateFlow<MainUiState> = repository.themeModelFlow
        .map<ThemeMode, MainUiState> { MainUiState.Success(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = MainUiState.Loading
        )

    fun changeTheme(mode: ThemeMode){

        syncOsNightMode(getApplication(), mode)

        viewModelScope.launch {
            repository.setTheme(mode)
        }
    }

    private fun syncOsNightMode(context: Context, mode: ThemeMode){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val uiModeManager = context.getSystemService(UiModeManager::class.java) ?: return
            val nightMode = when(mode){
                ThemeMode.LIGHT -> UiModeManager.MODE_NIGHT_NO
                ThemeMode.DARK -> UiModeManager.MODE_NIGHT_YES
                ThemeMode.SYSTEM -> UiModeManager.MODE_NIGHT_AUTO
            }
            uiModeManager.setApplicationNightMode(nightMode)
        }
    }
}
