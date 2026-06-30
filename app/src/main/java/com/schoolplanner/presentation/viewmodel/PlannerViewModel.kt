package com.schoolplanner.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schoolplanner.domain.model.Exam
import com.schoolplanner.domain.model.Homework
import com.schoolplanner.domain.model.TimetableSlot
import com.schoolplanner.domain.repository.PlannerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlannerViewModel @Inject constructor(private val repo: PlannerRepository) : ViewModel() {
    val timetable = repo.observeTimetable().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val homework = repo.observeHomework().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val exams = repo.observeExams().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addSlot(slot: TimetableSlot) = viewModelScope.launch { repo.addSlot(slot) }
    fun deleteSlot(slot: TimetableSlot) = viewModelScope.launch { repo.deleteSlot(slot) }
    fun addHomework(hw: Homework) = viewModelScope.launch { repo.addHomework(hw) }
    fun toggleHomework(hw: Homework) = viewModelScope.launch { repo.setHomeworkDone(hw.id, !hw.done) }
    fun deleteHomework(hw: Homework) = viewModelScope.launch { repo.deleteHomework(hw) }
    fun addExam(exam: Exam) = viewModelScope.launch { repo.addExam(exam) }
    fun deleteExam(exam: Exam) = viewModelScope.launch { repo.deleteExam(exam) }
}
