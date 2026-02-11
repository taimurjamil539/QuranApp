package com.pasvex.quranapp.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pasvex.quranapp.data.local.preferences.UserPrefs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class AppSettingsViewModel @Inject constructor(
    prefs: UserPrefs
) : ViewModel() {

    val uiState: StateFlow<AppSettingsState> =
        combine(prefs.darkTheme, prefs.fontScale) { dark, scale ->
            AppSettingsState(darkTheme = dark, fontScalePercent = scale)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppSettingsState())
}

data class AppSettingsState(
    val darkTheme: Boolean = false,
    val fontScalePercent: Int = 100
)
