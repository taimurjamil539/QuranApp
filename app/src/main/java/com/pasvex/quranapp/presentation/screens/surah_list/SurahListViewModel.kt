package com.pasvex.quranapp.presentation.screens.surah_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pasvex.quranapp.domain.model.Surah
import com.pasvex.quranapp.domain.usecase.GetLastReadUseCase
import com.pasvex.quranapp.domain.usecase.GetSurahsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class SurahListViewModel @Inject constructor(
    getSurahs: GetSurahsUseCase,
    getLastRead: GetLastReadUseCase
) : ViewModel() {

    private val query = MutableStateFlow("")

    val state: StateFlow<SurahListState> =
        combine(getSurahs(), getLastRead(), query) { surahs, lastRead, q ->
            val trimmed = q.trim()
            val filtered = if (trimmed.isBlank()) surahs
            else surahs.filter {
                it.nameEn.contains(trimmed, true) || it.nameAr.contains(trimmed, true)
            }
            SurahListState(
                query = q,
                items = filtered,
                lastRead = lastRead
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SurahListState())

    fun onQueryChange(value: String) {
        query.value = value
    }
}

data class SurahListState(
    val query: String = "",
    val items: List<Surah> = emptyList(),
    val lastRead: Pair<Int, Int>? = null // (surah, ayah)
)
