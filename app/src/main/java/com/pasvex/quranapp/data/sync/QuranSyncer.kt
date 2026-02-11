package com.pasvex.quranapp.data.sync

import com.pasvex.quranapp.data.local.dao.QuranDao
import com.pasvex.quranapp.data.remote.mapper.mergeAyahsToEntities
import com.pasvex.quranapp.data.remote.mapper.toEntity
import com.pasvex.quranapp.data.remote.source.QuranRemoteDataSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuranSyncer @Inject constructor(
    private val remote: QuranRemoteDataSource,
    private val dao: QuranDao
) {
    private val urduKey = "urdu_junagarhi" // change later if needed

    suspend fun syncIfDbEmpty() {
        val surahCount = dao.surahCount()
        val ayahCount = dao.ayahCount()
        if (surahCount > 0 && ayahCount > 0) return

        withContext(Dispatchers.IO) {
            val listResp = remote.getSurahList()
            val surahs = listResp.data ?: emptyList()

            // Insert surah meta first
            dao.insertSurahs(surahs.map { it.toEntity() })

            // For each surah: fetch Arabic + Urdu, merge, insert
            for (s in surahs) {
                val arabicResp = remote.getArabicSurah(s.number)
                val arabicAyahs = arabicResp.data?.ayahs ?: emptyList()

                val urduAyahs = remote.getUrduSurahTranslation(
                    surahNumber = s.number,
                    translationKey = urduKey
                )

                val merged = mergeAyahsToEntities(
                    surahNumber = s.number,
                    arabicAyahs = arabicAyahs,
                    urduAyahs = urduAyahs
                )

                dao.insertAyahs(merged)
            }
        }
    }
}
