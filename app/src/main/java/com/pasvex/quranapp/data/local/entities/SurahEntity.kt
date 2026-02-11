package com.pasvex.quranapp.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "surah")
data class SurahEntity(
    @PrimaryKey val number: Int,
    val nameAr: String,
    val nameEn: String,
    val ayahCount: Int
)
