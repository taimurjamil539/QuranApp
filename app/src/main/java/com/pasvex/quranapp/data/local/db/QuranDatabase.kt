package com.pasvex.quranapp.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.pasvex.quranapp.data.local.dao.QuranDao
import com.pasvex.quranapp.data.local.entities.AyahEntity
import com.pasvex.quranapp.data.local.entities.SurahEntity

@Database(
    entities = [SurahEntity::class, AyahEntity::class],
    version = 1,
    exportSchema = false
)
abstract class QuranDatabase : RoomDatabase() {
    abstract fun quranDao(): QuranDao
}
