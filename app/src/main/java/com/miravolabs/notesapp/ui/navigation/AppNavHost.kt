package com.miravolabs.notesapp.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.unit.IntOffset
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.miravolabs.notesapp.data.local.database.entity.NoteItem
import com.miravolabs.notesapp.data.repository.ThemeMode
import com.miravolabs.notesapp.ui.screens.AppInfo
import com.miravolabs.notesapp.ui.screens.ChangeLog
import com.miravolabs.notesapp.ui.screens.NoteDetails
import com.miravolabs.notesapp.ui.screens.NotesScreen
import com.miravolabs.notesapp.ui.screens.PrivacyPolicy
import com.miravolabs.notesapp.ui.screens.SettingsScreen
import com.miravolabs.notesapp.ui.screens.TasksScreen
import kotlin.reflect.typeOf

// ==================== Spring Physics & Motion Specs ====================
private val FabOrigin = TransformOrigin(0.89f, 0.90f)

private val FabOpenSpring = spring<Float>(
    dampingRatio = 0.88f,
    stiffness = 360f
)

private val FabCloseSpring = spring<Float>(
    dampingRatio = 0.94f,
    stiffness = 430f
)

private val DepthOpenSpringFloat = spring<Float>(
    dampingRatio = 0.88f,
    stiffness = 380f
)

private val DepthCloseSpringFloat = spring<Float>(
    dampingRatio = 0.94f,
    stiffness = 440f
)

private val DepthOpenSpringOffset = spring<IntOffset>(
    dampingRatio = 0.88f,
    stiffness = 380f
)

private val DepthCloseSpringOffset = spring<IntOffset>(
    dampingRatio = 0.94f,
    stiffness = 440f
)

private val TabSlideSpring = spring<IntOffset>(
    dampingRatio = Spring.DampingRatioNoBouncy,
    stiffness = 420f
)

private val SharedAxisSpring = spring<IntOffset>(
    dampingRatio = Spring.DampingRatioNoBouncy,
    stiffness = 400f
)

// ==================== Route Helpers ====================
private fun NavDestination?.bottomTabIndex(): Int? = when {
    this == null -> null
    hasRoute<AppRoute.Notes>() -> 0
    hasRoute<AppRoute.Tasks>() -> 1
    hasRoute<AppRoute.Settings>() -> 2
    else -> null
}

private fun NavDestination?.isSettingsSubScreen(): Boolean =
    this != null && (
            hasRoute<AppRoute.AppInfo>() ||
                    hasRoute<AppRoute.ChangeLog>() ||
                    hasRoute<AppRoute.PrivacyPolicy>()
            )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.tabSlideDirection():
        AnimatedContentTransitionScope.SlideDirection? {
    val from = initialState.destination.bottomTabIndex() ?: return null
    val to = targetState.destination.bottomTabIndex() ?: return null
    if (from == to) return null
    return if (to > from) {
        AnimatedContentTransitionScope.SlideDirection.Start
    } else {
        AnimatedContentTransitionScope.SlideDirection.End
    }
}

private fun AnimatedContentTransitionScope<NavBackStackEntry>.bottomTabEnterTransition(): EnterTransition {
    val direction = tabSlideDirection() ?: return fadeIn(tween(180))
    return slideIntoContainer(
        towards = direction,
        animationSpec = TabSlideSpring
    ) + fadeIn(animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing))
}

private fun AnimatedContentTransitionScope<NavBackStackEntry>.bottomTabExitTransition(): ExitTransition {
    val direction = tabSlideDirection() ?: return fadeOut(tween(180))
    return slideOutOfContainer(
        towards = direction,
        animationSpec = TabSlideSpring
    ) + fadeOut(animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing))
}

// Google Material 3 Shared Axis X (Settings Sub-Screens)
private fun AnimatedContentTransitionScope<NavBackStackEntry>.sharedAxisEnterForward(): EnterTransition =
    slideIntoContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Start,
        animationSpec = SharedAxisSpring,
        initialOffset = { (it * 0.28f).toInt() }
    ) + fadeIn(
        animationSpec = tween(
            durationMillis = 210,
            delayMillis = 50,
            easing = FastOutSlowInEasing
        )
    )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.sharedAxisExitForward(): ExitTransition =
    slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.Start,
        animationSpec = SharedAxisSpring,
        targetOffset = { (it * 0.20f).toInt() }
    ) + fadeOut(
        animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing)
    )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.sharedAxisEnterBackward(): EnterTransition =
    slideIntoContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.End,
        animationSpec = SharedAxisSpring,
        initialOffset = { (it * 0.20f).toInt() }
    ) + fadeIn(
        animationSpec = tween(
            durationMillis = 210,
            delayMillis = 40,
            easing = FastOutSlowInEasing
        )
    )

private fun AnimatedContentTransitionScope<NavBackStackEntry>.sharedAxisExitBackward(): ExitTransition =
    slideOutOfContainer(
        towards = AnimatedContentTransitionScope.SlideDirection.End,
        animationSpec = SharedAxisSpring,
        targetOffset = { (it * 0.28f).toInt() }
    ) + fadeOut(
        animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing)
    )

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    currentTheme: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit,
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.Notes,
        modifier = modifier
    ) {
        // ==================== 1. Notes (Tab 0) ====================
        composable<AppRoute.Notes>(
            enterTransition = { bottomTabEnterTransition() },
            exitTransition = {
                when {
                    targetState.destination.hasRoute<AppRoute.NewNote>() -> {
                        scaleOut(
                            targetScale = 0.96f,
                            animationSpec = FabOpenSpring
                        ) + fadeOut(
                            animationSpec = tween(
                                durationMillis = 160,
                                delayMillis = 90,
                                easing = FastOutSlowInEasing
                            )
                        )
                    }

                    targetState.destination.hasRoute<AppRoute.NoteDetails>() -> {
                        scaleOut(
                            targetScale = 0.95f,
                            animationSpec = DepthOpenSpringFloat
                        ) + fadeOut(
                            animationSpec = tween(
                                durationMillis = 180,
                                delayMillis = 40,
                                easing = FastOutSlowInEasing
                            )
                        )
                    }

                    else -> bottomTabExitTransition()
                }
            },
            popEnterTransition = {
                when {
                    initialState.destination.hasRoute<AppRoute.NewNote>() -> {
                        scaleIn(
                            initialScale = 0.96f,
                            animationSpec = FabCloseSpring
                        ) + fadeIn(
                            animationSpec = tween(durationMillis = 150, easing = FastOutSlowInEasing)
                        )
                    }

                    initialState.destination.hasRoute<AppRoute.NoteDetails>() -> {
                        scaleIn(
                            initialScale = 0.95f,
                            animationSpec = DepthCloseSpringFloat
                        ) + fadeIn(
                            animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
                        )
                    }

                    else -> bottomTabEnterTransition()
                }
            },
            popExitTransition = { bottomTabExitTransition() }
        ) { backStackEntry ->
            val snackbarMessage by backStackEntry.savedStateHandle
                .getStateFlow<String?>("note_message",null)
                .collectAsStateWithLifecycle()

            NotesScreen(
                snackbarMessage = snackbarMessage,
                onSnackbarShown = {
                    backStackEntry.savedStateHandle["note_message"] = null
                },
                onAddNote = {
                    navController.navigate(AppRoute.NewNote) { launchSingleTop = true }
                },
                onNoteDetails = { userNote ->
                    navController.navigate(AppRoute.NoteDetails(note = userNote)) {
                        launchSingleTop = true
                    }
                }
            )
        }

        // ==================== 2. New Note (FAB Bottom-End Bloom) ====================
        composable<AppRoute.NewNote>(
            enterTransition = {
                scaleIn(
                    initialScale = 0.08f,
                    transformOrigin = FabOrigin,
                    animationSpec = FabOpenSpring
                ) + fadeIn(
                    animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
                )
            },
            exitTransition = {
                scaleOut(
                    targetScale = 0.08f,
                    transformOrigin = FabOrigin,
                    animationSpec = FabCloseSpring
                ) + fadeOut(
                    animationSpec = tween(
                        durationMillis = 160,
                        delayMillis = 60,
                        easing = FastOutSlowInEasing
                    )
                )
            },
            popEnterTransition = {
                scaleIn(
                    initialScale = 0.95f,
                    animationSpec = DepthOpenSpringFloat
                ) + fadeIn(
                    animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
                )
            },
            popExitTransition = {
                scaleOut(
                    targetScale = 0.08f,
                    transformOrigin = FabOrigin,
                    animationSpec = FabCloseSpring
                ) + fadeOut(
                    animationSpec = tween(
                        durationMillis = 160,
                        delayMillis = 70,
                        easing = FastOutSlowInEasing
                    )
                )
            }
        ) {
            NoteDetails(
                note = null,
                onBackToNotesScreen = { message ->
                    if(message != null) {
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("note_message",message)
                    }
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                    }
                }
            )
        }

        // ==================== 3. Note Details (Google Depth Lift + Scale) ====================
        composable<AppRoute.NoteDetails>(
            typeMap = mapOf(typeOf<NoteItem>() to NotesType),
            enterTransition = {
                scaleIn(
                    initialScale = 0.92f,
                    animationSpec = DepthOpenSpringFloat
                ) + slideInVertically(
                    initialOffsetY = { (it * 0.04f).toInt() },
                    animationSpec = DepthOpenSpringOffset
                ) + fadeIn(
                    animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing)
                )
            },
            exitTransition = {
                scaleOut(
                    targetScale = 0.95f,
                    animationSpec = DepthOpenSpringFloat
                ) + fadeOut(
                    animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
                )
            },
            popEnterTransition = {
                scaleIn(
                    initialScale = 0.95f,
                    animationSpec = DepthCloseSpringFloat
                ) + fadeIn(
                    animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
                )
            },
            popExitTransition = {
                scaleOut(
                    targetScale = 0.92f,
                    animationSpec = DepthCloseSpringFloat
                ) + slideOutVertically(
                    targetOffsetY = { (it * 0.04f).toInt() },
                    animationSpec = DepthCloseSpringOffset
                ) + fadeOut(
                    animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing)
                )
            }
        ) { backStackEntry ->
            val noteParms = backStackEntry.toRoute<AppRoute.NoteDetails>()

            NoteDetails(
                note = noteParms.note,
                onBackToNotesScreen = { message ->
                    if(message != null){
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("note_message",message)
                    }
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                    }
                }
            )
        }

        // ==================== 4. Tasks (Tab 1) ====================
        composable<AppRoute.Tasks>(
            enterTransition = { bottomTabEnterTransition() },
            exitTransition = { bottomTabExitTransition() },
            popEnterTransition = { bottomTabEnterTransition() },
            popExitTransition = { bottomTabExitTransition() }
        ) {
            TasksScreen()
        }

        // ==================== 5. Settings (Tab 2) ====================
        composable<AppRoute.Settings>(
            enterTransition = { bottomTabEnterTransition() },
            exitTransition = {
                if (targetState.destination.isSettingsSubScreen()) {
                    sharedAxisExitForward()
                } else {
                    bottomTabExitTransition()
                }
            },
            popEnterTransition = {
                if (initialState.destination.isSettingsSubScreen()) {
                    sharedAxisEnterBackward()
                } else {
                    bottomTabEnterTransition()
                }
            },
            popExitTransition = { bottomTabExitTransition() }
        ) {
            SettingsScreen(
                currentTheme = currentTheme,
                onThemeChange = onThemeChange,
                onNavigateToAppInfo = {
                    navController.navigate(AppRoute.AppInfo) { launchSingleTop = true }
                },
                onNavigateToChangeLog = {
                    navController.navigate(AppRoute.ChangeLog) { launchSingleTop = true }
                },
                onNavigateToPrivacyPolicy = {
                    navController.navigate(AppRoute.PrivacyPolicy) { launchSingleTop = true }
                }
            )
        }

        // ==================== 6. Settings Sub-Screens (Google Shared Axis X) ====================
        composable<AppRoute.AppInfo>(
            enterTransition = { sharedAxisEnterForward() },
            exitTransition = { sharedAxisExitForward() },
            popEnterTransition = { sharedAxisEnterBackward() },
            popExitTransition = { sharedAxisExitBackward() }
        ) {
            AppInfo(
                onBackToSettings = {
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                    }
                }
            )
        }

        composable<AppRoute.ChangeLog>(
            enterTransition = { sharedAxisEnterForward() },
            exitTransition = { sharedAxisExitForward() },
            popEnterTransition = { sharedAxisEnterBackward() },
            popExitTransition = { sharedAxisExitBackward() }
        ) {
            ChangeLog(
                onBackToSettings = {
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                    }
                }
            )
        }

        composable<AppRoute.PrivacyPolicy>(
            enterTransition = { sharedAxisEnterForward() },
            exitTransition = { sharedAxisExitForward() },
            popEnterTransition = { sharedAxisEnterBackward() },
            popExitTransition = { sharedAxisExitBackward() }
        ) {
            PrivacyPolicy(
                onBackToSettings = {
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                    }
                }
            )
        }
    }
}