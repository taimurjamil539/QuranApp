package com.pasvex.quranapp.data.local.importer

import kotlinx.serialization.Serializable

@Serializable
data class QuranJsonDto(
    val surahs: List<SurahDto>,
    val ayahs: List<AyahDto>
)

@Serializable
data class SurahDto(
    val number: Int,
    val nameAr: String,
    val nameEn: String,
    val ayahCount: Int
)

@Serializable
data class AyahDto(
    val surahNumber: Int,
    val ayahNumber: Int,
    val arabic: String,
    val urdu: String
)
