package com.pasvex.quranapp.presentation.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pasvex.quranapp.data.local.preferences.UserPrefs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val prefs: UserPrefs
) : ViewModel() {

    val state: StateFlow<SettingsState> =
        combine(prefs.darkTheme, prefs.fontScale) { dark, scale ->
            SettingsState(darkTheme = dark, fontScale = scale)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SettingsState())

    fun setDarkTheme(v: Boolean) {
        viewModelScope.launch { prefs.setDarkTheme(v) }
    }

    fun setFontScale(v: Int) {
        viewModelScope.launch { prefs.setFontScale(v) }
    }
}

data class SettingsState(
    val darkTheme: Boolean = false,
    val fontScale: Int = 100
)
