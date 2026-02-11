package com.pasvex.quranapp.presentation.screens.surah_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pasvex.quranapp.domain.model.Ayah
import com.pasvex.quranapp.domain.usecase.BookmarkAyahUseCase
import com.pasvex.quranapp.domain.usecase.GetAyahsBySurahUseCase
import com.pasvex.quranapp.domain.usecase.SetLastReadUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SurahDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getAyahsBySurah: GetAyahsBySurahUseCase,
    private val bookmarkAyah: BookmarkAyahUseCase,
    private val setLastRead: SetLastReadUseCase
) : ViewModel() {

    private val surahNumber: Int = savedStateHandle["surahNumber"] ?: 1

    val state: StateFlow<SurahDetailState> =
        getAyahsBySurah(surahNumber)
            .map { SurahDetailState(surahNumber = surahNumber, ayahs = it) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SurahDetailState(surahNumber))

    fun onBookmarkClick(item: Ayah) {
        viewModelScope.launch {
            bookmarkAyah(item.surahNumber, item.ayahNumber, !item.isBookmarked)
        }
    }

    fun onAyahVisible(item: Ayah) {
        // call when user taps/reads; simple MVP
        viewModelScope.launch {
            setLastRead(item.surahNumber, item.ayahNumber)
        }
    }
}

data class SurahDetailState(
    val surahNumber: Int,
    val ayahs: List<Ayah> = emptyList()
)
