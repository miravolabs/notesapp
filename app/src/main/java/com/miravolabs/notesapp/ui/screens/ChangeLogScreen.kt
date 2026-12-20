package com.miravolabs.notesapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.miravolabs.notesapp.ui.AppTopBar
import com.miravolabs.notesapp.ui.components.AppTooltip

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeLog(onBackToSettings: () -> Unit) {

    Scaffold(
        topBar = {
            Column {
                AppTopBar(
                    title = {
                        Text(
                            text = "ChangeLog",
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
                                    modifier = Modifier.size(
                                        IconButtonDefaults.mediumIconSize
                                    )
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

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.Top
        ) {

            // Version 1.0.0
            item {
                ChangelogVersion("1.0.0 (2026-12-20)")

                ChangelogItem(
                    "Released the first official version of NoteApp."
                )

                ChangelogItem(
                    "Introduced a modern and organized experience for managing personal notes and daily tasks."
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Notes
            item {
                ChangelogVersion("Notes")

                ChangelogItem(
                    "Introduced a dedicated note management system for creating and managing personal notes."
                )

                ChangelogItem(
                    "Added the ability to pin important notes for quick access."
                )

                ChangelogItem(
                    "Added functionality to delete unwanted notes."
                )

                ChangelogItem(
                    "Implemented note sorting for better organization."
                )

                ChangelogItem(
                    "Added a Notes Summary to provide an overview of saved notes."
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Tasks
            item {
                ChangelogVersion("Tasks")

                ChangelogItem(
                    "Introduced a dedicated task management system."
                )

                ChangelogItem(
                    "Added task details for viewing individual task information."
                )

                ChangelogItem(
                    "Added functionality to delete unwanted tasks."
                )

                ChangelogItem(
                    "Implemented task sorting for better task organization."
                )

                ChangelogItem(
                    "Added a Task Summary to provide an overview of tasks."
                )

                ChangelogItem(
                    "Introduced Pending and Completed filter chips for filtering tasks by status."
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            // UI & UX
            item {
                ChangelogVersion("UI & UX")

                ChangelogItem(
                    "Introduced a modern and clean user interface."
                )

                ChangelogItem(
                    "Adopted Material 3 Expressive design principles."
                )

                ChangelogItem(
                    "Built the interface using Jetpack Compose for a native Android experience."
                )

                ChangelogItem(
                    "Focused on usability, consistent layouts, and intuitive navigation."
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Technology & Architecture
            item {
                ChangelogVersion("Technology & Architecture")

                ChangelogItem(
                    "Developed natively for Android using Kotlin."
                )

                ChangelogItem(
                    "Used Jetpack Compose for declarative UI development."
                )

                ChangelogItem(
                    "Integrated Room 3 for local database management."
                )

                ChangelogItem(
                    "Implemented ViewModel for managing UI state and application logic."
                )

                ChangelogItem(
                    "Integrated Hilt for dependency injection."
                )

                ChangelogItem(
                    "Implemented Preferences DataStore for persistent preference storage."
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Development
            item {
                ChangelogVersion("Development")

                ChangelogItem(
                    "Development started on December 11, 2026."
                )

                ChangelogItem(
                    "Initial development was completed on December 20, 2026."
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Developer
            item {
                ChangelogVersion("Developer")

                ChangelogItem(
                    "Designed and developed by Ahadujjaman Abir."
                )

                ChangelogItem(
                    "All application features, UI components, and development implementations were completed by Ahadujjaman Abir."
                )

                ChangelogItem(
                    "Developed under the MiravoLabs brand."
                )

                Text(
                    text = "© 2026 MiravoLabs. All rights reserved.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(
                        top = 16.dp,
                        bottom = 40.dp
                    )
                )
            }
        }
    }
}

@Composable
fun ChangelogVersion(version: String) {
    Text(
        text = version,
        color = MaterialTheme.colorScheme.onBackground,
        style = MaterialTheme.typography.titleLarge.copy(
            fontSize = 22.sp
        ),
        fontWeight = FontWeight.Normal,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun ChangelogItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.9f),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(
                end = 12.dp,
                start = 4.dp
            )
        )

        Text(
            text = text,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.9f),
            style = MaterialTheme.typography.bodyMedium.copy(
                lineHeight = 20.sp
            )
        )
    }
}
