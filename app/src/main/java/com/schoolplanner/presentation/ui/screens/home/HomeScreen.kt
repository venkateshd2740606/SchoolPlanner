package com.schoolplanner.presentation.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.schoolplanner.R
import com.schoolplanner.ads.AdManager
import com.schoolplanner.presentation.ui.components.AdBanner

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToTimetable: () -> Unit,
    onNavigateToHomework: () -> Unit,
    onNavigateToExams: () -> Unit,
    onNavigateToSettings: () -> Unit,
    adManager: AdManager,
    adsEnabled: Boolean = true
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.home_title), fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.settings))
                    }
                }
            )
        },
        bottomBar = { AdBanner(adManager, adsEnabled = adsEnabled) }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(stringResource(R.string.home_subtitle), style = MaterialTheme.typography.bodyLarge)
            HomeMenuButton(Icons.Default.CalendarMonth, stringResource(R.string.weekly_timetable), onNavigateToTimetable)
            HomeMenuButton(Icons.Default.Assignment, stringResource(R.string.homework_list), onNavigateToHomework)
            HomeMenuButton(Icons.Default.Event, stringResource(R.string.exam_calendar), onNavigateToExams)
        }
    }
}

@Composable
private fun HomeMenuButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    OutlinedButton(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Icon(icon, contentDescription = label)
        Spacer(Modifier.width(12.dp))
        Text(label, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, contentDescription = null)
    }
}
