package com.schoolplanner.presentation.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.schoolplanner.ads.AdManager
import com.schoolplanner.analytics.AnalyticsManager
import com.schoolplanner.domain.model.UserPreferences
import com.schoolplanner.presentation.ui.screens.consent.ConsentScreen
import com.schoolplanner.presentation.ui.screens.home.HomeScreen
import com.schoolplanner.presentation.ui.screens.onboarding.OnboardingScreen
import com.schoolplanner.presentation.ui.screens.planner.*
import com.schoolplanner.presentation.ui.screens.settings.SettingsScreen

sealed class Screen(val route: String) {
    data object Consent : Screen("consent")
    data object Onboarding : Screen("onboarding")
    data object Home : Screen("home")
    data object Timetable : Screen("timetable")
    data object Homework : Screen("homework")
    data object Exams : Screen("exams")
    data object AddTimetable : Screen("add_timetable")
    data object AddHomework : Screen("add_homework")
    data object AddExam : Screen("add_exam")
    data object Settings : Screen("settings")
}

@Composable
fun SchoolPlannerNavHost(
    navController: NavHostController,
    adManager: AdManager,
    analyticsManager: AnalyticsManager,
    preferences: UserPreferences,
    startDestination: String
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    DisposableEffect(navBackStackEntry?.destination?.route) {
        navBackStackEntry?.destination?.route?.let { analyticsManager.logScreenView(it) }
        onDispose { }
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Consent.route) {
            ConsentScreen(onComplete = {
                navController.navigate(Screen.Onboarding.route) { popUpTo(Screen.Consent.route) { inclusive = true } }
            })
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onComplete = {
                navController.navigate(Screen.Home.route) { popUpTo(Screen.Onboarding.route) { inclusive = true } }
            })
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToTimetable = { navController.navigate(Screen.Timetable.route) },
                onNavigateToHomework = { navController.navigate(Screen.Homework.route) },
                onNavigateToExams = { navController.navigate(Screen.Exams.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                adManager = adManager,
                adsEnabled = preferences.adsEnabled
            )
        }
        composable(Screen.Timetable.route) {
            TimetableScreen(
                onNavigateBack = { navController.navigateUp() },
                onAdd = { navController.navigate(Screen.AddTimetable.route) }
            )
        }
        composable(Screen.Homework.route) {
            HomeworkScreen(
                onNavigateBack = { navController.navigateUp() },
                onAdd = { navController.navigate(Screen.AddHomework.route) }
            )
        }
        composable(Screen.Exams.route) {
            ExamScreen(
                onNavigateBack = { navController.navigateUp() },
                onAdd = { navController.navigate(Screen.AddExam.route) }
            )
        }
        composable(Screen.AddTimetable.route) {
            AddTimetableScreen(onDone = { navController.navigateUp() })
        }
        composable(Screen.AddHomework.route) {
            AddHomeworkScreen(onDone = { navController.navigateUp() })
        }
        composable(Screen.AddExam.route) {
            AddExamScreen(onDone = { navController.navigateUp() })
        }
        composable(Screen.Settings.route) {
            val context = LocalContext.current
            SettingsScreen(
                onNavigateBack = { navController.navigateUp() },
                onNavigateToPrivacy = {
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://schoolplanner.game/privacy")))
                }
            )
        }
    }
}
