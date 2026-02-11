package com.pasvex.quranapp.data.remote.api

import com.google.gson.JsonElement
import retrofit2.http.GET
import retrofit2.http.Path

interface QuranEncApi {

    @GET("api/v1/translation/sura/{key}/{sura}")
    suspend fun getUrduTranslationBySurahRaw(
        @Path("key") key: String,
        @Path("sura") suraNumber: Int
    ): JsonElement
}
