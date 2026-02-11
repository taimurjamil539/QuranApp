package com.pasvex.quranapp.presentation.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pasvex.quranapp.domain.usecase.ImportIfNeededUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val importIfNeeded: ImportIfNeededUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SplashState())
    val state: StateFlow<SplashState> = _state

    init {
        viewModelScope.launch {
            runCatching {
                _state.value = SplashState(isLoading = true)
                importIfNeeded()
                _state.value = SplashState(isLoading = false, done = true)
            }.onFailure { e ->
                _state.value = SplashState(isLoading = false, error = e.message ?: "Import failed")
            }
        }
    }
}

data class SplashState(
    val isLoading: Boolean = true,
    val done: Boolean = false,
    val error: String? = null
)
