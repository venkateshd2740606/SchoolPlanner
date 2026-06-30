package com.schoolplanner.domain.repository

import com.schoolplanner.domain.model.Exam
import com.schoolplanner.domain.model.Homework
import com.schoolplanner.domain.model.TimetableSlot
import kotlinx.coroutines.flow.Flow

interface PlannerRepository {
    fun observeTimetable(): Flow<List<TimetableSlot>>
    suspend fun addSlot(slot: TimetableSlot): Long
    suspend fun deleteSlot(slot: TimetableSlot)

    fun observeHomework(): Flow<List<Homework>>
    suspend fun addHomework(hw: Homework): Long
    suspend fun setHomeworkDone(id: Long, done: Boolean)
    suspend fun deleteHomework(hw: Homework)

    fun observeExams(): Flow<List<Exam>>
    suspend fun addExam(exam: Exam): Long
    suspend fun deleteExam(exam: Exam)
}
