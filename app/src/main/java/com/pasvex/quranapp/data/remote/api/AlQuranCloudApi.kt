package com.pasvex.quranapp.data.remote.api

import com.pasvex.quranapp.data.remote.dto.AlQuranCloudResponse
import com.pasvex.quranapp.data.remote.dto.SurahListItemDto
import com.pasvex.quranapp.data.remote.dto.SurahWithAyahsDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AlQuranCloudApi {

    // GET /v1/surah  -> list of 114 surahs :contentReference[oaicite:4]{index=4}
    @GET("surah")
    suspend fun getSurahList(): AlQuranCloudResponse<List<SurahListItemDto>>

    // GET /v1/surah/{surah}/{edition}  -> surah ayahs text :contentReference[oaicite:5]{index=5}
    // edition example: "quran-uthmani"
    @GET("surah/{surah}/{edition}")
    suspend fun getSurahWithAyahs(
        @Path("surah") surah: Int,
        @Path("edition") edition: String = "quran-uthmani"
    ): AlQuranCloudResponse<SurahWithAyahsDto>
}
