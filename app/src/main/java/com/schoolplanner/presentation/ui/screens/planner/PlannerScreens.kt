package com.schoolplanner.presentation.ui.screens.planner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schoolplanner.R
import com.schoolplanner.domain.model.Exam
import com.schoolplanner.domain.model.Homework
import com.schoolplanner.domain.model.TimetableSlot
import com.schoolplanner.presentation.viewmodel.PlannerViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimetableScreen(onNavigateBack: () -> Unit, onAdd: () -> Unit, viewModel: PlannerViewModel = hiltViewModel()) {
    val slots by viewModel.timetable.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.weekly_timetable)) },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        },
        floatingActionButton = { FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, stringResource(R.string.add)) } }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                dayNames.forEachIndexed { i, name ->
                    Text(name, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                }
            }
            Spacer(Modifier.height(8.dp))
            val maxPeriod = (slots.maxOfOrNull { it.periodNum } ?: 6).coerceAtLeast(6)
            (1..maxPeriod).forEach { period ->
                Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.Top) {
                    Text("P$period", modifier = Modifier.width(28.dp), style = MaterialTheme.typography.labelSmall)
                    (1..6).forEach { day ->
                        val cell = slots.firstOrNull { it.dayOfWeek == day && it.periodNum == period }
                        Card(
                            modifier = Modifier.weight(1f).padding(2.dp).heightIn(min = 48.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Text(
                                cell?.subject?.take(8).orEmpty(),
                                modifier = Modifier.padding(4.dp),
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
            if (slots.isEmpty()) Text(stringResource(R.string.no_timetable), modifier = Modifier.padding(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeworkScreen(onNavigateBack: () -> Unit, onAdd: () -> Unit, viewModel: PlannerViewModel = hiltViewModel()) {
    val items by viewModel.homework.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.homework_list)) },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        },
        floatingActionButton = { FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, stringResource(R.string.add)) } }
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items, key = { it.id }) { hw ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = hw.done, onCheckedChange = { viewModel.toggleHomework(hw) })
                        Column(Modifier.weight(1f)) {
                            Text(hw.title, fontWeight = FontWeight.SemiBold)
                            Text("${hw.subject} · ${formatDate(hw.dueDate)}", style = MaterialTheme.typography.bodySmall)
                        }
                        IconButton(onClick = { viewModel.deleteHomework(hw) }) { Icon(Icons.Default.Delete, null) }
                    }
                }
            }
            if (items.isEmpty()) item { Text(stringResource(R.string.no_homework)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamScreen(onNavigateBack: () -> Unit, onAdd: () -> Unit, viewModel: PlannerViewModel = hiltViewModel()) {
    val items by viewModel.exams.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.exam_calendar)) },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        },
        floatingActionButton = { FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, stringResource(R.string.add)) } }
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items, key = { it.id }) { exam ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(exam.subject, fontWeight = FontWeight.Bold)
                        Text(formatDate(exam.date), style = MaterialTheme.typography.bodyMedium)
                        if (exam.syllabusNote.isNotBlank()) Text(exam.syllabusNote, style = MaterialTheme.typography.bodySmall)
                        TextButton(onClick = { viewModel.deleteExam(exam) }) { Text(stringResource(R.string.delete)) }
                    }
                }
            }
            if (items.isEmpty()) item { Text(stringResource(R.string.no_exams)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTimetableScreen(onDone: () -> Unit, viewModel: PlannerViewModel = hiltViewModel()) {
    var day by remember { mutableIntStateOf(1) }
    var period by remember { mutableIntStateOf(1) }
    var subject by remember { mutableStateOf("") }
    var start by remember { mutableStateOf("09:00") }
    var end by remember { mutableStateOf("09:45") }
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.add_timetable)) }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text(stringResource(R.string.subject)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = day.toString(), onValueChange = { day = it.toIntOrNull()?.coerceIn(1, 6) ?: day }, label = { Text(stringResource(R.string.day_of_week)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = period.toString(), onValueChange = { period = it.toIntOrNull()?.coerceAtLeast(1) ?: period }, label = { Text(stringResource(R.string.period)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = start, onValueChange = { start = it }, label = { Text(stringResource(R.string.start_time)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = end, onValueChange = { end = it }, label = { Text(stringResource(R.string.end_time)) }, modifier = Modifier.fillMaxWidth())
            Button(onClick = {
                if (subject.isNotBlank()) {
                    viewModel.addSlot(TimetableSlot(dayOfWeek = day, periodNum = period, subject = subject, startTime = start, endTime = end))
                    onDone()
                }
            }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.save)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddHomeworkScreen(onDone: () -> Unit, viewModel: PlannerViewModel = hiltViewModel()) {
    var subject by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var dueMillis by remember { mutableLongStateOf(System.currentTimeMillis() + 86400000L) }
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.add_homework)) }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text(stringResource(R.string.subject)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text(stringResource(R.string.title)) }, modifier = Modifier.fillMaxWidth())
            Text(stringResource(R.string.due_date_label, formatDate(dueMillis)))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(1, 3, 7).forEach { days ->
                    OutlinedButton(onClick = { dueMillis = System.currentTimeMillis() + days * 86400000L }) {
                        Text(stringResource(R.string.days_from_now, days))
                    }
                }
            }
            Button(onClick = {
                if (subject.isNotBlank() && title.isNotBlank()) {
                    viewModel.addHomework(Homework(subject = subject, title = title, dueDate = dueMillis))
                    onDone()
                }
            }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.save)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExamScreen(onDone: () -> Unit, viewModel: PlannerViewModel = hiltViewModel()) {
    var subject by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var dateMillis by remember { mutableLongStateOf(System.currentTimeMillis() + 7 * 86400000L) }
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.add_exam)) }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text(stringResource(R.string.subject)) }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text(stringResource(R.string.syllabus_note)) }, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(7, 14, 30).forEach { days ->
                    OutlinedButton(onClick = { dateMillis = System.currentTimeMillis() + days * 86400000L }) {
                        Text(stringResource(R.string.days_from_now, days))
                    }
                }
            }
            Text(stringResource(R.string.exam_date_label, formatDate(dateMillis)))
            Button(onClick = {
                if (subject.isNotBlank()) {
                    viewModel.addExam(Exam(subject = subject, date = dateMillis, syllabusNote = note))
                    onDone()
                }
            }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.save)) }
        }
    }
}

private fun formatDate(millis: Long): String =
    SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(millis))
