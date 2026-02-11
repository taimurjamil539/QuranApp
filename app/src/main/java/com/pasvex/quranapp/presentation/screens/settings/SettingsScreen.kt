package com.pasvex.quranapp.presentation.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    vm: SettingsViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Dark Theme")
                Switch(
                    checked = state.darkTheme,
                    onCheckedChange = vm::setDarkTheme
                )
            }

            Text("Font Size (${state.fontScale}%)")
            Slider(
                value = state.fontScale.toFloat(),
                onValueChange = { vm.setFontScale(it.toInt()) },
                valueRange = 80f..140f
            )

            Text(
                text = "Note: Font scale apply Part 5 me text styles pe.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
