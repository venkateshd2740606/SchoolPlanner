package com.schoolplanner.data.local.database.dao

import androidx.room.*
import com.schoolplanner.data.local.database.entity.ExamEntity
import com.schoolplanner.data.local.database.entity.HomeworkEntity
import com.schoolplanner.data.local.database.entity.TimetableSlotEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlannerDao {
    @Query("SELECT * FROM timetable_slots ORDER BY dayOfWeek, periodNum")
    fun observeTimetable(): Flow<List<TimetableSlotEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSlot(slot: TimetableSlotEntity): Long

    @Delete
    suspend fun deleteSlot(slot: TimetableSlotEntity)

    @Query("SELECT * FROM homework ORDER BY dueDate ASC")
    fun observeHomework(): Flow<List<HomeworkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHomework(hw: HomeworkEntity): Long

    @Query("UPDATE homework SET done = :done WHERE id = :id")
    suspend fun setHomeworkDone(id: Long, done: Boolean)

    @Delete
    suspend fun deleteHomework(hw: HomeworkEntity)

    @Query("SELECT * FROM exams ORDER BY date ASC")
    fun observeExams(): Flow<List<ExamEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExam(exam: ExamEntity): Long

    @Delete
    suspend fun deleteExam(exam: ExamEntity)
}
