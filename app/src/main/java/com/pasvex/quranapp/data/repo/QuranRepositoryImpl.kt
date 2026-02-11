package com.pasvex.quranapp.data.repo

import com.pasvex.quranapp.data.local.dao.QuranDao
import com.pasvex.quranapp.data.local.preferences.UserPrefs
import com.pasvex.quranapp.data.mapper.toDomain
import com.pasvex.quranapp.data.sync.QuranSyncer
import com.pasvex.quranapp.domain.model.Ayah
import com.pasvex.quranapp.domain.model.Surah
import com.pasvex.quranapp.domain.repo.QuranRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuranRepositoryImpl @Inject constructor(
    private val dao: QuranDao,
    private val prefs: UserPrefs,
    private val syncer: QuranSyncer
) : QuranRepository {

    override fun getSurahList(): Flow<List<Surah>> =
        dao.getSurahList().map { list -> list.map { it.toDomain() } }

    override fun getAyahsBySurah(surahNumber: Int): Flow<List<Ayah>> =
        dao.getAyahsBySurah(surahNumber).map { list -> list.map { it.toDomain() } }

    override fun search(query: String): Flow<List<Ayah>> =
        dao.searchAyahs(query.trim()).map { list -> list.map { it.toDomain() } }

    override suspend fun setBookmark(surahNumber: Int, ayahNumber: Int, bookmarked: Boolean) {
        dao.setBookmark(surahNumber, ayahNumber, bookmarked)
    }

    override fun getBookmarks(): Flow<List<Ayah>> =
        dao.getBookmarks().map { list -> list.map { it.toDomain() } }

    override suspend fun setLastRead(surahNumber: Int, ayahNumber: Int) {
        prefs.setLastRead(surahNumber, ayahNumber)
    }

    override fun getLastRead(): Flow<Pair<Int, Int>?> = prefs.lastRead

    override suspend fun importIfNeeded() {
        // old name, but ab is ka matlab sync from API if needed
        syncer.syncIfDbEmpty()
        prefs.setImportDone(true)
    }
}
