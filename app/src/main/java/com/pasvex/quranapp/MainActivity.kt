package com.pasvex.quranapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.pasvex.quranapp.presentation.navigation.AppNavHost
import com.pasvex.quranapp.presentation.ui.theme.QuranAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vm: com.pasvex.quranapp.presentation.settings.AppSettingsViewModel = hiltViewModel()
            val st by vm.uiState.collectAsState()

            QuranAppTheme(
                darkTheme = st.darkTheme,
                fontScalePercent = st.fontScalePercent
            ) {
                AppNavHost()
            }
        }

    }
}
