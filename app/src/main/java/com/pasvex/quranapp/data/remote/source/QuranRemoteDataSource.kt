package com.pasvex.quranapp.data.remote.source

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.google.gson.reflect.TypeToken
import com.pasvex.quranapp.data.remote.api.AlQuranCloudApi
import com.pasvex.quranapp.data.remote.api.QuranEncApi
import com.pasvex.quranapp.data.remote.dto.QuranEncAyahDto
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuranRemoteDataSource @Inject constructor(
    private val cloudApi: AlQuranCloudApi,
    private val encApi: QuranEncApi
) {
    private val gson = Gson()

    suspend fun getSurahList() = cloudApi.getSurahList()

    suspend fun getArabicSurah(surahNumber: Int) =
        cloudApi.getSurahWithAyahs(surahNumber, edition = "quran-uthmani")

    suspend fun getUrduSurahTranslation(surahNumber: Int, translationKey: String): List<QuranEncAyahDto> {
        val raw: JsonElement = encApi.getUrduTranslationBySurahRaw(translationKey, surahNumber)

        // ✅ Case 1: API returns direct array
        if (raw.isJsonArray) {
            val type = object : TypeToken<List<QuranEncAyahDto>>() {}.type
            return gson.fromJson(raw, type)
        }

        // ✅ Case 2: API returns object wrapper like { "result": [ ... ] }
        if (raw.isJsonObject) {
            val obj = raw.asJsonObject

            val result = obj.get("result")
            if (result != null && result.isJsonArray) {
                val type = object : TypeToken<List<QuranEncAyahDto>>() {}.type
                return gson.fromJson(result, type)
            }

            // ✅ Case 3: error object
            throw IllegalStateException("QuranEnc returned object: ${obj.toString().take(250)}")
        }

        throw IllegalStateException("QuranEnc returned unexpected JSON: ${raw.toString().take(250)}")
    }
}
