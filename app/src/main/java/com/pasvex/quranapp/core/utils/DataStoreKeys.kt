package com.pasvex.quranapp.core.utils

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey

object DataStoreKeys {
    val IMPORT_DONE = booleanPreferencesKey("import_done")
    val LAST_READ_SURAH = intPreferencesKey("last_read_surah")
    val LAST_READ_AYAH = intPreferencesKey("last_read_ayah")
    val DARK_THEME = booleanPreferencesKey("dark_theme")
    val FONT_SCALE = intPreferencesKey("font_scale") // 100 = normal

}
