package com.pasvex.quranapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.pasvex.quranapp.data.local.entities.AyahEntity
import com.pasvex.quranapp.data.local.entities.SurahEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuranDao {

    @Query("SELECT * FROM surah ORDER BY number ASC")
    fun getSurahList(): Flow<List<SurahEntity>>

    @Query("SELECT * FROM ayah WHERE surahNumber = :surahNumber ORDER BY ayahNumber ASC")
    fun getAyahsBySurah(surahNumber: Int): Flow<List<AyahEntity>>

    @Query("""
        SELECT * FROM ayah 
        WHERE arabic LIKE '%' || :query || '%' 
           OR urdu LIKE '%' || :query || '%'
        ORDER BY surahNumber ASC, ayahNumber ASC
    """)
    fun searchAyahs(query: String): Flow<List<AyahEntity>>

    @Query("SELECT * FROM ayah WHERE isBookmarked = 1 ORDER BY surahNumber ASC, ayahNumber ASC")
    fun getBookmarks(): Flow<List<AyahEntity>>

    @Query("UPDATE ayah SET isBookmarked = :bookmarked WHERE surahNumber = :surah AND ayahNumber = :ayah")
    suspend fun setBookmark(surah: Int, ayah: Int, bookmarked: Boolean)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSurahs(items: List<SurahEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAyahs(items: List<AyahEntity>)

    @Query("SELECT COUNT(*) FROM surah")
    suspend fun surahCount(): Int
    @Query("SELECT COUNT(*) FROM ayah")
    suspend fun ayahCount(): Int

}
