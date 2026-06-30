package com.schoolplanner.multiplayer

import com.schoolplanner.domain.model.SchoolPlannerGame
import com.schoolplanner.domain.model.Difficulty
import com.schoolplanner.domain.model.HabitStepMode
import com.schoolplanner.domain.model.MultiplayerMode
import com.schoolplanner.domain.model.MultiplayerSession
import com.schoolplanner.engine.SchoolPlannerEngine
import com.schoolplanner.engine.SchoolPlannerGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: SchoolPlannerGame? = null
    private var botGame: SchoolPlannerGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = SchoolPlannerGenerator.generate(seed, 1, difficulty)
        val game = SchoolPlannerEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): SchoolPlannerGame? = playerGame

    fun applyPlayerAction(game: SchoolPlannerGame, action: (SchoolPlannerGame) -> SchoolPlannerGame): SchoolPlannerGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): SchoolPlannerGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            HabitStepMode.STORY -> {
                if (SchoolPlannerEngine.canNextStoryLine(game)) {
                    SchoolPlannerEngine.nextStoryLine(game)
                } else {
                    SchoolPlannerEngine.nextStep(game)
                }
            }
            HabitStepMode.QUIZ -> {
                val answer = SchoolPlannerEngine.botQuizAnswer(game) ?: return game
                val answered = SchoolPlannerEngine.selectQuizAnswer(game, answer)
                if (answered.lastAnswerCorrect == true) SchoolPlannerEngine.nextStep(answered) else answered
            }
            HabitStepMode.STICKER -> SchoolPlannerEngine.collectSticker(game)
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = SchoolPlannerGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = SchoolPlannerEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
