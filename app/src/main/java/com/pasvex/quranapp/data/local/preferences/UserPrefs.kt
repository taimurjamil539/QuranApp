package com.pasvex.quranapp.data.local.preferences


import android.content.Context
import androidx.datastore.preferences.core.edit
import com.pasvex.quranapp.core.utils.DataStoreKeys
import com.pasvex.quranapp.core.utils.appDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.first


@Singleton
class UserPrefs @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val ds = context.appDataStore

    val importDone: Flow<Boolean> = ds.data.map { it[DataStoreKeys.IMPORT_DONE] ?: false }

    suspend fun setImportDone(done: Boolean) {
        ds.edit { it[DataStoreKeys.IMPORT_DONE] = done }
    }

    val lastRead: Flow<Pair<Int, Int>?> = ds.data.map { prefs ->
        val s = prefs[DataStoreKeys.LAST_READ_SURAH]
        val a = prefs[DataStoreKeys.LAST_READ_AYAH]
        if (s == null || a == null) null else (s to a)
    }

    suspend fun setLastRead(surah: Int, ayah: Int) {
        ds.edit {
            it[DataStoreKeys.LAST_READ_SURAH] = surah
            it[DataStoreKeys.LAST_READ_AYAH] = ayah
        }
    }
    val darkTheme: Flow<Boolean> = ds.data.map { it[DataStoreKeys.DARK_THEME] ?: false }
    val fontScale: Flow<Int> = ds.data.map { it[DataStoreKeys.FONT_SCALE] ?: 100 }

    suspend fun setDarkTheme(value: Boolean) {
        ds.edit { it[DataStoreKeys.DARK_THEME] = value }
    }

    suspend fun setFontScale(value: Int) {
        ds.edit { it[DataStoreKeys.FONT_SCALE] = value.coerceIn(80, 140) }
    }

    suspend fun clearLastRead() {
        ds.edit {
            it.remove(DataStoreKeys.LAST_READ_SURAH)
            it.remove(DataStoreKeys.LAST_READ_AYAH)
        }
    }
}
