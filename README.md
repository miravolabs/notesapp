# NotesApp

A simple Android app for managing notes and daily tasks, built with Kotlin and Jetpack Compose. I built this project while learning modern Android development, focusing on clean structure, smooth UI interactions, and keeping data safe locally.

Current version: `1.0.0`

## Screenshots

<p align="center">
  <img src="screenshots/screenshot_1.png" alt="Screenshot 1" width="23%" />
  <img src="screenshots/screenshot_2.png" alt="Screenshot 2" width="23%" />
  <img src="screenshots/screenshot_3.png" alt="Screenshot 3" width="23%" />
  <img src="screenshots/screenshot_4.png" alt="Screenshot 4" width="23%" />
</p>

## Features

### Notes
- Create, edit, and delete notes
- Pin and unpin important notes
- Filter notes by All, Favorites, and Others
- Search notes by title
- Sort notes (Newest first / Oldest first)
- Undo option via snackbar after deleting a note
- View note metadata (created and updated time) and a summary of total notes and storage size

### Tasks
- Add and delete tasks
- Mark tasks as completed or pending
- Filter tasks by All, Pending, and Completed
- Sort tasks (Newest first, Oldest first, Completed first, Pending first)
- Undo option via snackbar after deleting a task
- Task details bottom sheet and a summary dialog showing total, remaining, and completed tasks

### General
- Light, Dark, and System theme modes saved locally with DataStore
- UI state preserved across configuration changes (such as screen rotation)
- Type-safe navigation with custom transitions
- Reusable tooltips with haptic feedback
- Splash screen, App Info, Change Log, and Privacy Policy screens

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **Architecture:** MVVM with Repository pattern and `StateFlow`
- **Dependency Injection:** Dagger Hilt (with KSP)
- **Database:** Room 3 with bundled SQLite driver
- **Preferences:** Jetpack DataStore Preferences
- **Navigation:** Navigation Compose with Kotlin Serialization
- **Lifecycle:** ViewModel Compose, `collectAsStateWithLifecycle`
- **Other:** AndroidX Core SplashScreen

## Project Structure

```text
com.miravolabs.noteapp
├── data
│   ├── local
│   │   ├── database
│   │   │   ├── dao
│   │   │   ├── entity
│   │   │   └── AppDatabase.kt
│   │   └── datastore
│   │       └── AppDataStore.kt
│   └── repository
│       ├── NoteRepository.kt
│       ├── SettingsRepository.kt
│       └── TaskRepository.kt
├── di
│   └── AppModule.kt
├── ui
│   ├── components
│   ├── navigation
│   ├── screens
│   ├── theme
│   ├── App.kt
│   └── AppTopBar.kt
├── viewmodel
│   ├── NoteDetailsViewModel.kt
│   ├── NoteViewModel.kt
│   ├── SettingsViewModel.kt
│   └── TaskViewModel.kt
├── MainActivity.kt
└── NoteApp.kt