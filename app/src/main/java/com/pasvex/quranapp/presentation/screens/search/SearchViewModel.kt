package com.pasvex.quranapp.presentation.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pasvex.quranapp.domain.model.Ayah
import com.pasvex.quranapp.domain.usecase.SearchAyahsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchAyahs: SearchAyahsUseCase
) : ViewModel() {

    private val query = MutableStateFlow("")

    val state: StateFlow<SearchState> =
        query
            .debounce(250)
            .flatMapLatest { q ->
                if (q.trim().length < 2) flowOf(emptyList())
                else searchAyahs(q.trim())
            }
            .map { results ->
                SearchState(
                    query = query.value,
                    results = results
                )
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SearchState())

    fun onQueryChange(v: String) { query.value = v }
}

data class SearchState(
    val query: String = "",
    val results: List<Ayah> = emptyList()
)
