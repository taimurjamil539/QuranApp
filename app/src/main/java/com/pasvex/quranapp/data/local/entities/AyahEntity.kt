package com.pasvex.quranapp.data.local.entities

import androidx.room.Entity

@Entity(
    tableName = "ayah",
    primaryKeys = ["surahNumber", "ayahNumber"]
)
data class AyahEntity(
    val surahNumber: Int,
    val ayahNumber: Int,
    val arabic: String,
    val urdu: String,
    val isBookmarked: Boolean = false
)
