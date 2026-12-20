package com.miravolabs.notesapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBackIos
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.miravolabs.notesapp.ui.AppTopBar
import com.miravolabs.notesapp.ui.components.AppTooltip

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicy(onBackToSettings: () -> Unit) {

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column {
                AppTopBar(
                    title = {
                        Text(
                            text = "Privacy Policy",
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    navigationIcon = {
                        AppTooltip(
                            text = "Back",
                            position = TooltipAnchorPosition.Below
                        ) {
                            IconButton(
                                onClick = { onBackToSettings() },
                                shapes = IconButtonDefaults.shapes()
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Outlined.ArrowBackIos,
                                    contentDescription = "Back To Settings",
                                    modifier = Modifier.size(IconButtonDefaults.mediumIconSize)
                                )
                            }
                        }
                    },
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                )

                HorizontalDivider(
                    thickness = 0.5.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            SelectionContainer {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    // Document Header
                    Text(
                        text = "NoteApp Privacy Policy",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.semantics { heading() }
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Effective Date: December 2026  •  Developer: Miravolabs",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Application ID: com.miravolabs.notesapp",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    PolicyBodyText(
                        text = "At Miravolabs, we build productivity software with privacy as a core architectural principle. " +
                                "NoteApp is designed to run entirely offline on your Android device so your personal thoughts, notes, " +
                                "tasks, and preferences never leave your hands."
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    PolicySubHeader("Privacy at a Glance")
                    Spacer(modifier = Modifier.height(6.dp))

                    PolicyBulletItem(
                        label = "100% Local Storage",
                        description = "All notes, tasks, sorting preferences, and theme settings are stored privately on your device."
                    )
                    PolicyBulletItem(
                        label = "Zero Data Collection",
                        description = "We do not collect personal information, analytics, crash telemetry, or advertising identifiers."
                    )
                    PolicyBulletItem(
                        label = "Full User Control",
                        description = "You can create, modify, or permanently erase your local data at any time without an account."
                    )

                    PolicyDivider()

                    // Section 1
                    PolicySectionHeader("1. Scope & Architectural Philosophy")
                    PolicyBodyText(
                        text = "This Privacy Policy applies to the NoteApp mobile application (package namespace " +
                                "com.miravolabs.notesapp), developed and published by Miravolabs. NoteApp is built upon a " +
                                "clean MVVM (Model-View-ViewModel) architecture using Kotlin, Jetpack Compose, and Material 3. " +
                                "This strict separation between UI state, business logic, and local storage ensures predictable " +
                                "behavior and keeps all user-generated content strictly confined to your device."
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Section 2
                    PolicySectionHeader("2. Information We Do Not Collect")
                    PolicyBodyText(
                        text = "NoteApp does not require user registration, sign-in credentials, or internet connectivity " +
                                "to operate. Miravolabs does not operate remote collection servers for NoteApp, and we do not " +
                                "collect, rent, sell, or share any of the following:"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PolicyBulletItem(
                        label = "Personal Identifiers",
                        description = "No names, email addresses, phone numbers, contacts, or account tokens are requested or collected."
                    )
                    PolicyBulletItem(
                        label = "User Content",
                        description = "Your notes, pinned items, tasks, completion statuses, and search queries are never uploaded to any cloud service."
                    )
                    PolicyBulletItem(
                        label = "Device & Usage Telemetry",
                        description = "NoteApp contains no third-party advertising SDKs, behavioral analytics trackers, or cross-app tracking tools."
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Section 3
                    PolicySectionHeader("3. Core Features & How Your Data Is Handled")
                    PolicyBodyText(
                        text = "Every productivity and customization feature inside NoteApp processes your inputs " +
                                "exclusively within your device's local execution environment:"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PolicyBulletItem(
                        label = "Notes Management",
                        description = "Allows you to create, edit, pin, delete, search, and dynamically sort notes. " +
                                "All text content, pin states, and ordering metadata remain in local storage, and search " +
                                "filtering occurs strictly in local memory."
                    )
                    PolicyBulletItem(
                        label = "Task Management",
                        description = "Enables you to add tasks, toggle completion statuses, delete items, and organize " +
                                "lists using custom sorting rules. Task records are stored and updated locally without external sync."
                    )
                    PolicyBulletItem(
                        label = "Theme Customization",
                        description = "Supports Light, Dark, and System theme modes. When System mode is chosen, NoteApp " +
                                "reads the Android operating system's night mode state through Android's UI Mode Manager solely " +
                                "to match your device appearance."
                    )
                    PolicyBulletItem(
                        label = "Informational & Legal Screens",
                        description = "Includes dedicated App Info, Change Log, and Privacy Policy screens packaged directly " +
                                "within the app bundle so you can review version details and legal notices offline."
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Section 4
                    PolicySectionHeader("4. Local Persistence & Data Processing Technologies")
                    PolicyBodyText(
                        text = "To deliver fast, reliable, and offline-capable performance, NoteApp relies exclusively on " +
                                "modern on-device persistence and reactive frameworks:"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PolicyBulletItem(
                        label = "Room 3.0 & Bundled SQLite",
                        description = "Your notes and tasks are persisted in a private, structured local SQLite database " +
                                "managed by AndroidX Room 3.0 with bundled SQLite and KSP (Kotlin Symbol Processing) compile-time " +
                                "verification. Bundled SQLite ensures consistent and secure database operations across Android versions."
                    )
                    PolicyBulletItem(
                        label = "Preferences DataStore",
                        description = "User settings—such as selected theme modes and custom sorting rules—are stored " +
                                "asynchronously on-device using Jetpack Preferences DataStore."
                    )
                    PolicyBulletItem(
                        label = "Kotlin Coroutines & Flow",
                        description = "All database reads, writes, sorting updates, and search queries run asynchronously " +
                                "on background threads via Kotlin Coroutines and Flow, keeping data processing local and responsive."
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Section 5
                    PolicySectionHeader("5. Permissions, Security & Release Integrity")
                    PolicyBodyText(
                        text = "NoteApp is engineered with the principle of least privilege and modern Android security safeguards:"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PolicyBulletItem(
                        label = "No Invasive Runtime Permissions",
                        description = "NoteApp does not request access to your camera, microphone, precise location, " +
                                "contacts, call logs, or external shared media directories."
                    )
                    PolicyBulletItem(
                        label = "Application Sandbox Isolation",
                        description = "Both the Room SQLite database and DataStore files are stored inside Android's " +
                                "private app sandbox, making them inaccessible to other installed applications and protected by " +
                                "Android device-level encryption when your screen lock is active."
                    )
                    PolicyBulletItem(
                        label = "Type-Safe Internal Navigation",
                        description = "Screen transitions are handled via Jetpack Navigation Compose paired with Kotlinx " +
                                "Serialization, ensuring strict compile-time route safety without external URL redirects."
                    )
                    PolicyBulletItem(
                        label = "R8 Code Optimization",
                        description = "Production release builds are compiled using R8 code shrinking and optimization " +
                                "to remove unused code paths, reduce binary footprint, and strengthen application integrity."
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Section 6
                    PolicySectionHeader("6. Data Retention & Your Deletion Rights")
                    PolicyBodyText(
                        text = "Because Miravolabs never stores your information on external servers, retention is " +
                                "controlled entirely by you:"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PolicyBulletItem(
                        label = "Deleting Notes or Tasks",
                        description = "Deleting an item inside NoteApp immediately removes its record from your local Room SQLite database."
                    )
                    PolicyBulletItem(
                        label = "Complete Data Erasure",
                        description = "Clearing NoteApp's storage from Android System Settings or uninstalling the application " +
                                "permanently deletes all local databases and Preferences DataStore files from your device."
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Section 7
                    PolicySectionHeader("7. Children's Privacy")
                    PolicyBodyText(
                        text = "NoteApp does not knowingly collect, process, or solicit personal data from children under " +
                                "the age of 13 (or the minimum legal age in your jurisdiction), as the application does not " +
                                "collect personal information from any user."
                    )

                    PolicyDivider()

                    // Section 8: Google & Open Source Libraries
                    PolicySectionHeader("8. Google, AndroidX & Open-Source Libraries")
                    PolicyBodyText(
                        text = "NoteApp is built using official Google Jetpack, AndroidX, and JetBrains open-source " +
                                "libraries. These libraries run strictly locally on your device to render the user interface, " +
                                "manage lifecycle states, and persist local data; they do not transmit analytics or user data " +
                                "on behalf of Miravolabs. Major libraries and technologies include:"
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    PolicyBulletItem(
                        label = "Jetpack Compose & Material 3 (Extended Material Icons)",
                        description = "Provided by Google / AndroidX (Apache License 2.0) for building NoteApp's dynamic, " +
                                "reactive, and adaptive Material You interface."
                    )
                    PolicyBulletItem(
                        label = "AndroidX Room 3.0, Bundled SQLite & KSP",
                        description = "Provided by Google / AndroidX (Apache License 2.0) for local structured database " +
                                "persistence and compile-time SQL verification."
                    )
                    PolicyBulletItem(
                        label = "AndroidX Preferences DataStore",
                        description = "Provided by Google / AndroidX (Apache License 2.0) for storing local user " +
                                "preferences and theme configurations."
                    )
                    PolicyBulletItem(
                        label = "Jetpack Navigation Compose & Kotlinx Serialization",
                        description = "Provided by Google / AndroidX and JetBrains (Apache License 2.0) for type-safe " +
                                "in-app screen navigation."
                    )
                    PolicyBulletItem(
                        label = "Kotlin, Coroutines & Flow",
                        description = "Provided by JetBrains (Apache License 2.0) for safe application logic and " +
                                "asynchronous reactive data streams."
                    )
                    PolicyBulletItem(
                        label = "AndroidX Core Splashscreen, Activity Compose & Lifecycle Runtime KTX",
                        description = "Provided by Google / AndroidX (Apache License 2.0) for smooth app launch transitions, " +
                                "system inset handling, and lifecycle-aware state management."
                    )
                    PolicyBulletItem(
                        label = "R8 Optimizer",
                        description = "Provided by Google / Android Open Source Project (BSD-3-Clause License) for " +
                                "release build shrinking and optimization."
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Section 9
                    PolicySectionHeader("9. Updates to This Privacy Policy")
                    PolicyBodyText(
                        text = "Miravolabs may update this Privacy Policy periodically to reflect new features, " +
                                "library upgrades, or regulatory clarifications. Any revisions will be updated directly within " +
                                "this Privacy Policy screen with an updated Effective Date and summarized in the in-app " +
                                "Change Log screen."
                    )

                    PolicyDivider()

                    // Section 10: Copyright & Contact
                    PolicySectionHeader("10. Copyright, Trademarks & Contact")
                    PolicyBodyText(
                        text = "© 2026 Miravolabs. All rights reserved."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PolicyBodyText(
                        text = "NoteApp (com.miravolabs.notesapp), including its original source code, MVVM architecture " +
                                "implementation, design composition, and branding, is the intellectual property of Miravolabs. " +
                                "Android, Jetpack Compose, Material 3, Room, DataStore, and AndroidX are trademarks of Google LLC. " +
                                "Kotlin is a registered trademark of JetBrains s.r.o. All open-source components remain the " +
                                "property of their respective copyright holders under their applicable open-source licenses."
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    PolicyBodyText(
                        text = "If you have any questions, feedback, or privacy inquiries regarding NoteApp, please " +
                                "contact Miravolabs at miravolabs@gmail.com"
                    )

                    Spacer(modifier = Modifier.height(28.dp))
                }
            }
        }
    }
}

@Composable
private fun PolicySectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier
            .padding(bottom = 8.dp)
            .semantics { heading() }
    )
}

@Composable
private fun PolicySubHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.semantics { heading() }
    )
}

@Composable
private fun PolicyBodyText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        lineHeight = 22.sp
    )
}

@Composable
private fun PolicyBulletItem(
    label: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(end = 10.dp)
        )
        Text(
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                ) {
                    append("$label: ")
                }
                withStyle(
                    SpanStyle(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    append(description)
                }
            },
            style = MaterialTheme.typography.bodyMedium,
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun PolicyDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 22.dp),
        thickness = 0.5.dp,
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
    )
}