package com.pasvex.quranapp.data.mapper

import com.pasvex.quranapp.data.local.entities.AyahEntity
import com.pasvex.quranapp.data.local.entities.SurahEntity
import com.pasvex.quranapp.domain.model.Ayah
import com.pasvex.quranapp.domain.model.Surah

fun SurahEntity.toDomain() = Surah(
    number = number,
    nameAr = nameAr,
    nameEn = nameEn,
    ayahCount = ayahCount
)

fun AyahEntity.toDomain() = Ayah(
    surahNumber = surahNumber,
    ayahNumber = ayahNumber,
    arabic = arabic,
    urdu = urdu,
    isBookmarked = isBookmarked
)
