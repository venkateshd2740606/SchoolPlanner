package com.schoolplanner.domain.repository

import com.schoolplanner.domain.model.Achievement
import com.schoolplanner.domain.model.ChallengeRecord
import com.schoolplanner.domain.model.ChallengeType
import com.schoolplanner.domain.model.SchoolPlannerGame
import com.schoolplanner.domain.model.SchoolPlannerLevel
import com.schoolplanner.domain.model.Difficulty
import com.schoolplanner.domain.model.EconomyState
import com.schoolplanner.domain.model.PuzzleProfile
import com.schoolplanner.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): SchoolPlannerGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): SchoolPlannerGame
    suspend fun createTutorialGame(tutorialIndex: Int): SchoolPlannerGame?
    suspend fun createEndlessGame(wave: Int): SchoolPlannerGame
    suspend fun saveGame(game: SchoolPlannerGame): Long
    suspend fun getGame(gameId: Long): SchoolPlannerGame?
    suspend fun getInProgressGame(): SchoolPlannerGame?
    fun observeInProgressGame(): Flow<SchoolPlannerGame?>
    suspend fun completeGame(game: SchoolPlannerGame): SchoolPlannerGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): SchoolPlannerLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): SchoolPlannerGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: SchoolPlannerGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: SchoolPlannerGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.schoolplanner.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.schoolplanner.domain.model.UserPreferences) -> com.schoolplanner.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
