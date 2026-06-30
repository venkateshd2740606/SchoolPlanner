package com.schoolplanner.data.repository

import com.schoolplanner.data.local.database.dao.PlannerDao
import com.schoolplanner.data.local.database.entity.ExamEntity
import com.schoolplanner.data.local.database.entity.HomeworkEntity
import com.schoolplanner.data.local.database.entity.TimetableSlotEntity
import com.schoolplanner.domain.model.Exam
import com.schoolplanner.domain.model.Homework
import com.schoolplanner.domain.model.TimetableSlot
import com.schoolplanner.domain.repository.PlannerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlannerRepositoryImpl @Inject constructor(private val dao: PlannerDao) : PlannerRepository {
    override fun observeTimetable(): Flow<List<TimetableSlot>> =
        dao.observeTimetable().map { list -> list.map { it.toDomain() } }

    override suspend fun addSlot(slot: TimetableSlot): Long =
        dao.insertSlot(slot.toEntity())

    override suspend fun deleteSlot(slot: TimetableSlot) =
        dao.deleteSlot(slot.toEntity())

    override fun observeHomework(): Flow<List<Homework>> =
        dao.observeHomework().map { list -> list.map { it.toDomain() } }

    override suspend fun addHomework(hw: Homework): Long =
        dao.insertHomework(hw.toEntity())

    override suspend fun setHomeworkDone(id: Long, done: Boolean) =
        dao.setHomeworkDone(id, done)

    override suspend fun deleteHomework(hw: Homework) =
        dao.deleteHomework(hw.toEntity())

    override fun observeExams(): Flow<List<Exam>> =
        dao.observeExams().map { list -> list.map { it.toDomain() } }

    override suspend fun addExam(exam: Exam): Long =
        dao.insertExam(exam.toEntity())

    override suspend fun deleteExam(exam: Exam) =
        dao.deleteExam(exam.toEntity())

    private fun TimetableSlotEntity.toDomain() = TimetableSlot(id, dayOfWeek, periodNum, subject, startTime, endTime)
    private fun TimetableSlot.toEntity() = TimetableSlotEntity(id, dayOfWeek, periodNum, subject, startTime, endTime)
    private fun HomeworkEntity.toDomain() = Homework(id, subject, title, dueDate, done)
    private fun Homework.toEntity() = HomeworkEntity(id, subject, title, dueDate, done)
    private fun ExamEntity.toDomain() = Exam(id, subject, date, syllabusNote)
    private fun Exam.toEntity() = ExamEntity(id, subject, date, syllabusNote)
}
