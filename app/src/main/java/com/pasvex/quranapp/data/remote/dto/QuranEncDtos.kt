package com.pasvex.quranapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class QuranEncAyahDto(
    @SerializedName("sura") val sura: Int,
    @SerializedName("aya") val aya: Int,
    @SerializedName("translation") val translation: String,
    @SerializedName("footnotes") val footnotes: String?
)
