package com.miravolabs.notesapp

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.miravolabs.notesapp.data.repository.ThemeMode
import com.miravolabs.notesapp.ui.App
import com.miravolabs.notesapp.ui.theme.NoteTheme
import com.miravolabs.notesapp.viewmodel.MainUiState
import com.miravolabs.notesapp.viewmodel.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val settingsViewModel: SettingsViewModel by viewModels()

    private var isFirstFrameReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        var uiState: MainUiState by mutableStateOf(MainUiState.Loading)

        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                settingsViewModel.uiState
                    .onEach { newState ->
                        if (newState is MainUiState.Success) {
                            val isDark = when (newState.themeMode) {
                                ThemeMode.LIGHT -> false
                                ThemeMode.DARK -> true
                                ThemeMode.SYSTEM -> isSystemInDarkMode()
                            }
                            applyEdgeToEdgeStyle(isDark)
                        }
                        uiState = newState
                    }
                    .collect()
            }
        }

        splashScreen.setKeepOnScreenCondition {
            uiState is MainUiState.Loading || !isFirstFrameReady
        }

        splashScreen.setOnExitAnimationListener { splashProvider ->
            val fadeOut = ObjectAnimator.ofFloat(splashProvider.view, View.ALPHA, 1f, 0f).apply {
                duration = 280L
                interpolator = AccelerateDecelerateInterpolator()
                addListener(object : AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: Animator) {
                        splashProvider.remove()
                    }
                })
            }
            splashProvider.view.postOnAnimation {
                fadeOut.start()
            }
        }

        setContent {
            val currentState = uiState
            if (currentState is MainUiState.Success) {
                val isDarkTheme = when (currentState.themeMode) {
                    ThemeMode.LIGHT -> false
                    ThemeMode.DARK -> true
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                }

                DisposableEffect(isDarkTheme) {
                    applyEdgeToEdgeStyle(isDarkTheme)
                    onDispose {}
                }

                LaunchedEffect(Unit) {
                    withFrameNanos { }
                    isFirstFrameReady = true
                }

                NoteTheme(
                    darkTheme = isDarkTheme,
                    animateTheme = true,
                ) {
                    App(
                        currentTheme = currentState.themeMode,
                        onThemeChange = settingsViewModel::changeTheme
                    )
                }
            }
        }
    }

    private fun isSystemInDarkMode(): Boolean =
        (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                Configuration.UI_MODE_NIGHT_YES

    private fun applyEdgeToEdgeStyle(isDarkTheme: Boolean) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                Color.TRANSPARENT,
                Color.TRANSPARENT,
            ) { isDarkTheme },
            navigationBarStyle = SystemBarStyle.auto(
                lightScrim,
                darkScrim,
            ) { isDarkTheme },
        )
    }

    private companion object {
        val lightScrim = Color.argb(0xe6, 0xFF, 0xFF, 0xFF)
        val darkScrim = Color.argb(0x80, 0x1b, 0x1b, 0x1b)
    }
}