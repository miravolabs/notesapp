package com.miravolabs.notesapp.ui.navigation

import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute {

    @Serializable
    data object Notes : AppRoute

    @Serializable
    data object NewNote: AppRoute

    @Serializable
    data class NoteDetails(
        val note: NoteItem
    ) : AppRoute

    @Serializable
    data object Tasks : AppRoute

    @Serializable
    data object Settings: AppRoute

    @Serializable
    data object AppInfo: AppRoute

    @Serializable
    data object ChangeLog: AppRoute

    @Serializable
    data object PrivacyPolicy: AppRoute

}