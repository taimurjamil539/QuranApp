package com.pasvex.quranapp.domain.repo

import com.pasvex.quranapp.domain.model.Ayah
import com.pasvex.quranapp.domain.model.Surah
import kotlinx.coroutines.flow.Flow

interface QuranRepository {
    fun getSurahList(): Flow<List<Surah>>
    fun getAyahsBySurah(surahNumber: Int): Flow<List<Ayah>>
    fun search(query: String): Flow<List<Ayah>>

    suspend fun setBookmark(surahNumber: Int, ayahNumber: Int, bookmarked: Boolean)
    fun getBookmarks(): Flow<List<Ayah>>

    suspend fun setLastRead(surahNumber: Int, ayahNumber: Int)
    fun getLastRead(): Flow<Pair<Int, Int>?> // (surah, ayah) or null

    suspend fun importIfNeeded() // first launch JSON -> Room
}
