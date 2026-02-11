package com.pasvex.quranapp.presentation.screens.bookmarks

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
fun BookmarksScreen(
    onBack: () -> Unit,
    onOpenAyah: (surah: Int, ayah: Int) -> Unit,
    vm: BookmarksViewModel = hiltViewModel()
) {
    val items by vm.items.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bookmarks") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Back") }
                }
            )
        }
    ) { pad ->
        if (items.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(pad)
                    .fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) { Text("No bookmarks yet") }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(pad)
                    .padding(12.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(items, key = { "${it.surahNumber}-${it.ayahNumber}" }) { ayah ->
                    BookmarkRow(ayah = ayah, onClick = { onOpenAyah(ayah.surahNumber, ayah.ayahNumber) })
                }
            }
        }
    }
}

@Composable
private fun BookmarkRow(ayah: Ayah, onClick: () -> Unit) {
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
