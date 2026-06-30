package com.schoolplanner.di

import com.schoolplanner.data.repository.ChallengeRepositoryImpl
import com.schoolplanner.data.repository.GameRepositoryImpl
import com.schoolplanner.data.repository.PlannerRepositoryImpl
import com.schoolplanner.data.repository.PreferencesRepositoryImpl
import com.schoolplanner.data.repository.ProgressionRepositoryImpl
import com.schoolplanner.domain.repository.ChallengeRepository
import com.schoolplanner.domain.repository.GameRepository
import com.schoolplanner.domain.repository.PlannerRepository
import com.schoolplanner.domain.repository.PreferencesRepository
import com.schoolplanner.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
    @Binds @Singleton abstract fun bindPlannerRepository(impl: PlannerRepositoryImpl): PlannerRepository
}
