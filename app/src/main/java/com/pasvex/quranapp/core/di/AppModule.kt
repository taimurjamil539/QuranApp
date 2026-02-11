package com.pasvex.quranapp.core.di

import android.content.Context
import androidx.room.Room
import com.pasvex.quranapp.data.local.dao.QuranDao
import com.pasvex.quranapp.data.local.db.QuranDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.pasvex.quranapp.data.repo.QuranRepositoryImpl
import com.pasvex.quranapp.domain.repo.QuranRepository


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDb(@ApplicationContext context: Context): QuranDatabase {
        return Room.databaseBuilder(
            context,
            QuranDatabase::class.java,
            "quran.db"
        ).build()
    }
    @Provides
    @Singleton
    fun provideQuranRepository(
        impl: QuranRepositoryImpl
    ): QuranRepository = impl


    @Provides
    @Singleton
    fun provideDao(db: QuranDatabase): QuranDao = db.quranDao()
}
