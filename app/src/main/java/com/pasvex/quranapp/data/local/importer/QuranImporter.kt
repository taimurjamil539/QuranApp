package com.pasvex.quranapp.data.local.importer

import android.content.Context
import com.pasvex.quranapp.data.local.dao.QuranDao
import com.pasvex.quranapp.data.local.entities.AyahEntity
import com.pasvex.quranapp.data.local.entities.SurahEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuranImporter @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dao: QuranDao
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun importIfDbEmpty(assetFileName: String = "quran_urdu.json") {
        val count = dao.surahCount()
        if (count > 0) return

        withContext(Dispatchers.IO) {
            val raw = context.assets.open(assetFileName).bufferedReader().use { it.readText() }
            val parsed = json.decodeFromString(QuranJsonDto.serializer(), raw)

            val surahEntities = parsed.surahs.map {
                SurahEntity(
                    number = it.number,
                    nameAr = it.nameAr,
                    nameEn = it.nameEn,
                    ayahCount = it.ayahCount
                )
            }

            val ayahEntities = parsed.ayahs.map {
                AyahEntity(
                    surahNumber = it.surahNumber,
                    ayahNumber = it.ayahNumber,
                    arabic = it.arabic,
                    urdu = it.urdu,
                    isBookmarked = false
                )
            }

            dao.insertSurahs(surahEntities)
            dao.insertAyahs(ayahEntities)
        }
    }
}
