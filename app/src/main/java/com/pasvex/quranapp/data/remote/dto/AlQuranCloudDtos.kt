package com.pasvex.quranapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AlQuranCloudResponse<T>(
    @SerializedName("code") val code: Int?,
    @SerializedName("status") val status: String?,
    @SerializedName("data") val data: T?
)

data class SurahListItemDto(
    @SerializedName("number") val number: Int,
    @SerializedName("name") val nameAr: String,
    @SerializedName("englishName") val nameEn: String,
    @SerializedName("numberOfAyahs") val ayahCount: Int
)

data class SurahWithAyahsDto(
    @SerializedName("number") val number: Int,
    @SerializedName("name") val nameAr: String,
    @SerializedName("englishName") val nameEn: String,
    @SerializedName("numberOfAyahs") val ayahCount: Int,
    @SerializedName("ayahs") val ayahs: List<AyahTextDto>
)

data class AyahTextDto(
    @SerializedName("numberInSurah") val ayahNumber: Int,
    @SerializedName("text") val text: String
)
