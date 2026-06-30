package com.schoolplanner.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.schoolplanner.data.local.database.dao.AchievementDao
import com.schoolplanner.data.local.database.dao.ChallengeDao
import com.schoolplanner.data.local.database.dao.EconomyDao
import com.schoolplanner.data.local.database.dao.GameDao
import com.schoolplanner.data.local.database.dao.ProfileDao
import com.schoolplanner.data.local.database.dao.StatsDao
import com.schoolplanner.data.local.database.entity.ProfileEntity
import com.schoolplanner.data.local.database.entity.AchievementEntity
import com.schoolplanner.data.local.database.entity.ChallengeEntity
import com.schoolplanner.data.local.database.entity.EconomyEntity
import com.schoolplanner.data.local.database.entity.GameEntity
import com.schoolplanner.data.local.database.entity.StatsEntity
import com.schoolplanner.data.local.database.entity.TimetableSlotEntity
import com.schoolplanner.data.local.database.entity.HomeworkEntity
import com.schoolplanner.data.local.database.entity.ExamEntity
import com.schoolplanner.data.local.database.dao.PlannerDao

@Database(
    entities = [
        GameEntity::class,
        StatsEntity::class,
        AchievementEntity::class,
        ChallengeEntity::class,
        EconomyEntity::class,
        ProfileEntity::class,
        TimetableSlotEntity::class,
        HomeworkEntity::class,
        ExamEntity::class
    ],
    version = 4,
    exportSchema = true
)
abstract class SchoolPlannerDatabase : RoomDatabase() {
    abstract fun gameDao(): GameDao
    abstract fun statsDao(): StatsDao
    abstract fun achievementDao(): AchievementDao
    abstract fun challengeDao(): ChallengeDao
    abstract fun economyDao(): EconomyDao
    abstract fun profileDao(): ProfileDao
    abstract fun plannerDao(): PlannerDao
}
