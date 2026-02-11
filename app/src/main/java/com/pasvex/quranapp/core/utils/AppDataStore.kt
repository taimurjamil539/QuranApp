package com.pasvex.quranapp.core.utils

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

val Context.appDataStore by preferencesDataStore(name = "quran_prefs")
