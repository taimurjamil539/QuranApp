package com.pasvex.quranapp.core.di

import com.pasvex.quranapp.data.remote.api.AlQuranCloudApi
import com.pasvex.quranapp.data.remote.api.QuranEncApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AlQuranCloudRetrofit

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class QuranEncRetrofit

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttp(): OkHttpClient {
        val logger = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        return OkHttpClient.Builder()
            .addInterceptor(logger)
            .build()
    }

    @Provides
    @Singleton
    @AlQuranCloudRetrofit
    fun provideAlQuranCloudRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://api.alquran.cloud/") // :contentReference[oaicite:8]{index=8}
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    @QuranEncRetrofit
    fun provideQuranEncRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://quranenc.com/") // :contentReference[oaicite:9]{index=9}
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideAlQuranCloudApi(@AlQuranCloudRetrofit retrofit: Retrofit): AlQuranCloudApi =
        retrofit.create(AlQuranCloudApi::class.java)

    @Provides
    @Singleton
    fun provideQuranEncApi(@QuranEncRetrofit retrofit: Retrofit): QuranEncApi =
        retrofit.create(QuranEncApi::class.java)
}
