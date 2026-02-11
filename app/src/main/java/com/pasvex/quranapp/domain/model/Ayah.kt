package com.pasvex.quranapp.domain.model

data class Ayah(
    val surahNumber: Int,
    val ayahNumber: Int,
    val arabic: String,
    val urdu: String,
    val isBookmarked: Boolean = false
)
