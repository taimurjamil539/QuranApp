package com.pasvex.quranapp.data.remote.mapper

import com.pasvex.quranapp.data.local.entities.AyahEntity
import com.pasvex.quranapp.data.local.entities.SurahEntity
import com.pasvex.quranapp.data.remote.dto.AyahTextDto
import com.pasvex.quranapp.data.remote.dto.QuranEncAyahDto
import com.pasvex.quranapp.data.remote.dto.SurahListItemDto

fun SurahListItemDto.toEntity() = SurahEntity(
    number = number,
    nameAr = nameAr,
    nameEn = nameEn,
    ayahCount = ayahCount
)

fun mergeAyahsToEntities(
    surahNumber: Int,
    arabicAyahs: List<AyahTextDto>,
    urduAyahs: List<QuranEncAyahDto>
): List<AyahEntity> {
    val urduMap = urduAyahs.associateBy { it.aya } // aya = ayahNumber

    return arabicAyahs.map { a ->
        val urdu = urduMap[a.ayahNumber]?.translation ?: ""
        AyahEntity(
            surahNumber = surahNumber,
            ayahNumber = a.ayahNumber,
            arabic = a.text,
            urdu = urdu,
            isBookmarked = false
        )
    }
}
