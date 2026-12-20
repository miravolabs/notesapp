package com.miravolabs.notesapp.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

val Context.notesAppDateStore: DataStore<Preferences> by preferencesDataStore(name = "notes_app_datastore")