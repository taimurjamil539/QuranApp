package com.pasvex.quranapp.presentation.screens.surah_detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pasvex.quranapp.domain.model.Ayah
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurahDetailScreen(
    surahNumber: Int,
    scrollToAyah: Int, // -1 if none
    onBack: () -> Unit,
    vm: SurahDetailViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(scrollToAyah, state.ayahs.size) {
        if (scrollToAyah > 0 && state.ayahs.isNotEmpty()) {
            val index = (scrollToAyah - 1).coerceIn(0, state.ayahs.lastIndex)
            scope.launch { listState.scrollToItem(index) }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Surah $surahNumber") },
                navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }
            )
        }
    ) { pad ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .padding(pad)
                .padding(12.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(state.ayahs, key = { "${it.surahNumber}-${it.ayahNumber}" }) { ayah ->
                AyahCard(
                    ayah = ayah,
                    onBookmark = { vm.onBookmarkClick(ayah) },
                    onRead = { vm.onAyahVisible(ayah) }
                )
            }
        }
    }
}

@Composable
private fun AyahCard(
    ayah: Ayah,
    onBookmark: () -> Unit,
    onRead: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("آیت ${ayah.ayahNumber}", style = MaterialTheme.typography.titleMedium)
                TextButton(onClick = onBookmark) {
                    Text(if (ayah.isBookmarked) "Bookmarked" else "Bookmark")
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(ayah.arabic, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(10.dp))
            Text(ayah.urdu, style = MaterialTheme.typography.bodyMedium)

            Spacer(Modifier.height(10.dp))
            OutlinedButton(onClick = onRead) {
                Text("Mark as Last Read")
            }
        }
    }
}
