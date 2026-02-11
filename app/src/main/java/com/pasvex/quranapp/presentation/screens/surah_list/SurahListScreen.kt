package com.pasvex.quranapp.presentation.screens.surah_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurahListScreen(
    onOpenSurah: (Int) -> Unit,
    onOpenSurahWithAyah: (surah: Int, ayah: Int) -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenSettings: () -> Unit,
    vm: SurahListViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Surah List") },
                actions = {
                    TextButton(onClick = onOpenSearch) { Text("Search") }
                    TextButton(onClick = onOpenBookmarks) { Text("Bookmarks") }
                    TextButton(onClick = onOpenSettings) { Text("Settings") }
                }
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
                label = { Text("Search Surah") },
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            // ✅ CONTINUE READING BANNER (Last Read)
            state.lastRead?.let { (surahNo, ayahNo) ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                text = "Continue Reading",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(text = "Surah $surahNo • Ayah $ayahNo")
                        }
                        Button(
                            onClick = { onOpenSurahWithAyah(surahNo, ayahNo) }
                        ) {
                            Text("Open")
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.items, key = { it.number }) { surah ->
                    SurahRow(
                        surah = surah,
                        onClick = { onOpenSurah(surah.number) }
                    )
                }
            }
        }
    }
}

@Composable
private fun SurahRow(
    surah: com.pasvex.quranapp.domain.model.Surah,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = "${surah.number}. ${surah.nameEn}",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = surah.nameAr,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Text(
                text = "${surah.ayahCount} ayahs",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
