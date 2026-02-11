package com.pasvex.quranapp.presentation.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pasvex.quranapp.domain.model.Ayah

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onBack: () -> Unit,
    onOpenAyah: (surah: Int, ayah: Int) -> Unit,
    vm: SearchViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .padding(12.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = state.query,
                onValueChange = vm::onQueryChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Arabic/Urdu search") },
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            if (state.results.isEmpty() && state.query.trim().length >= 2) {
                Text("No results")
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.results, key = { "${it.surahNumber}-${it.ayahNumber}" }) { ayah ->
                    SearchRow(ayah = ayah, onClick = { onOpenAyah(ayah.surahNumber, ayah.ayahNumber) })
                }
            }
        }
    }
}

@Composable
private fun SearchRow(ayah: Ayah, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(Modifier.padding(14.dp)) {
            Text("Surah ${ayah.surahNumber} • Ayah ${ayah.ayahNumber}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text(ayah.arabic, maxLines = 2)
            Spacer(Modifier.height(6.dp))
            Text(ayah.urdu, maxLines = 2)
        }
    }
}
