package com.schoolplanner.di

import android.content.Context
import androidx.room.Room
import com.schoolplanner.data.local.database.SchoolPlannerDatabase
import com.schoolplanner.data.local.database.dao.AchievementDao
import com.schoolplanner.data.local.database.dao.ChallengeDao
import com.schoolplanner.data.local.database.dao.EconomyDao
import com.schoolplanner.data.local.database.dao.GameDao
import com.schoolplanner.data.local.database.dao.ProfileDao
import com.schoolplanner.data.local.database.dao.PlannerDao
import com.schoolplanner.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SchoolPlannerDatabase =
        Room.databaseBuilder(context, SchoolPlannerDatabase::class.java, "schoolplanner.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: SchoolPlannerDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: SchoolPlannerDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: SchoolPlannerDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: SchoolPlannerDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: SchoolPlannerDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: SchoolPlannerDatabase): ProfileDao = db.profileDao()
    @Provides fun providePlannerDao(db: SchoolPlannerDatabase): PlannerDao = db.plannerDao()
}
