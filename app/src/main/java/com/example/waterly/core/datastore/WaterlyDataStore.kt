package com.example.waterly.core.datastore

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

val Context.waterlyDataStore by preferencesDataStore(
    name = "waterly_preferences"
)
