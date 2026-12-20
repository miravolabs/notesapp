package com.miravolabs.notesapp.ui.navigation

import android.net.Uri
import android.os.Bundle
import androidx.navigation.NavType
import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import kotlinx.serialization.json.Json

val NotesType = object  : NavType<NoteItem>(isNullableAllowed = false){

    override fun get(bundle: Bundle, key: String): NoteItem? {
        return bundle.getString(key)?.let { Json.decodeFromString<NoteItem>(it) }
    }

    override fun parseValue(value: String): NoteItem {
        return Json.decodeFromString(Uri.decode(value))
    }

    override fun serializeAsValue(value: NoteItem): String {
        return Uri.encode(Json.encodeToString(value))
    }

    override fun put(bundle: Bundle, key: String, value: NoteItem) {
        bundle.putString(key, Json.encodeToString(value))
    }
}