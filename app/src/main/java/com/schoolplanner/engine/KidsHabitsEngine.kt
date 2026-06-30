package com.schoolplanner.engine

import com.schoolplanner.domain.model.GameStatus
import com.schoolplanner.domain.model.HabitStepMode
import com.schoolplanner.domain.model.SchoolPlannerGame
import com.schoolplanner.domain.model.SchoolPlannerLevel

object SchoolPlannerEngine {

    fun createInitialGame(level: SchoolPlannerLevel): SchoolPlannerGame = SchoolPlannerGame(level = level)

    fun validateLevel(level: SchoolPlannerLevel): Boolean {
        val lesson = level.lesson
        if (lesson.storyLines.isEmpty()) return false
        if (lesson.quizOptions.size != SchoolPlannerLevel.OPTIONS_PER_QUIZ) return false
        if (lesson.quizCorrectIndex !in 0 until SchoolPlannerLevel.OPTIONS_PER_QUIZ) return false
        return true
    }

    fun currentStep(game: SchoolPlannerGame): HabitStepMode? = game.currentStep

    fun canNextStoryLine(game: SchoolPlannerGame): Boolean =
        !game.isCompleted &&
            game.currentStep == HabitStepMode.STORY &&
            !game.awaitingAdvance &&
            game.currentStoryLineIndex < game.level.lesson.storyLines.lastIndex

    fun canAdvanceFromStory(game: SchoolPlannerGame): Boolean =
        !game.isCompleted &&
            game.currentStep == HabitStepMode.STORY &&
            !game.awaitingAdvance &&
            game.currentStoryLineIndex >= game.level.lesson.storyLines.lastIndex

    fun nextStoryLine(game: SchoolPlannerGame): SchoolPlannerGame {
        if (!canNextStoryLine(game)) return game
        return game.copy(
            currentStoryLineIndex = game.currentStoryLineIndex + 1,
            moves = game.moves + 1,
            lastPlayedAt = System.currentTimeMillis()
        )
    }

    fun nextStep(game: SchoolPlannerGame): SchoolPlannerGame {
        if (game.isCompleted) return game
        if (game.awaitingAdvance && game.lastAnswerCorrect != true) return game
        val step = game.currentStep ?: return game
        if (step == HabitStepMode.STORY && !canAdvanceFromStory(game)) return game

        val now = System.currentTimeMillis()
        val nextIndex = game.currentStepIndex + 1
        if (nextIndex >= game.level.steps.size) {
            return completeLesson(game, now)
        }
        return game.copy(
            currentStepIndex = nextIndex,
            currentStoryLineIndex = 0,
            quizSelectedIndex = null,
            quizAnswered = false,
            eliminatedQuizOptions = emptySet(),
            awaitingAdvance = false,
            lastAnswerCorrect = null,
            moves = game.moves + 1,
            lastPlayedAt = now
        )
    }

    fun canAnswerQuiz(game: SchoolPlannerGame): Boolean =
        !game.isCompleted &&
            game.currentStep == HabitStepMode.QUIZ &&
            !game.quizAnswered &&
            !game.awaitingAdvance

    fun selectQuizAnswer(game: SchoolPlannerGame, index: Int): SchoolPlannerGame {
        if (!canAnswerQuiz(game)) return game
        if (index !in 0 until SchoolPlannerLevel.OPTIONS_PER_QUIZ) return game
        if (index in game.eliminatedQuizOptions) return game

        val correct = index == game.level.lesson.quizCorrectIndex
        val newScore = game.score + if (correct) 1 else 0
        val newStreak = if (correct) game.streak + 1 else 0
        val newBestStreak = maxOf(game.bestStreak, newStreak)
        val now = System.currentTimeMillis()

        return if (correct) {
            game.copy(
                quizSelectedIndex = index,
                quizAnswered = true,
                score = newScore,
                streak = newStreak,
                bestStreak = newBestStreak,
                awaitingAdvance = true,
                lastAnswerCorrect = true,
                moves = game.moves + 1,
                lastPlayedAt = now
            )
        } else {
            game.copy(
                quizSelectedIndex = index,
                score = newScore,
                streak = newStreak,
                bestStreak = newBestStreak,
                awaitingAdvance = true,
                lastAnswerCorrect = false,
                moves = game.moves + 1,
                lastPlayedAt = now
            )
        }
    }

    fun advanceAfterQuiz(game: SchoolPlannerGame): SchoolPlannerGame {
        if (!game.awaitingAdvance || game.lastAnswerCorrect != false) return game
        return game.copy(
            awaitingAdvance = false,
            quizSelectedIndex = null,
            lastAnswerCorrect = null,
            lastPlayedAt = System.currentTimeMillis()
        )
    }

    fun canCollectSticker(game: SchoolPlannerGame): Boolean =
        !game.isCompleted &&
            game.currentStep == HabitStepMode.STICKER &&
            !game.stickerCollected

    fun collectSticker(game: SchoolPlannerGame): SchoolPlannerGame {
        if (!canCollectSticker(game)) return game
        val now = System.currentTimeMillis()
        val lessonId = game.level.lesson.id
        val sticker = game.level.lesson.stickerReward
        return completeLesson(
            game.copy(
                stickerCollected = true,
                completedLessons = game.completedLessons + lessonId,
                stickersEarned = game.stickersEarned + sticker,
                moves = game.moves + 1,
                lastPlayedAt = now
            ),
            now
        )
    }

    private fun completeLesson(game: SchoolPlannerGame, now: Long): SchoolPlannerGame {
        val lessonId = game.level.lesson.id
        val sticker = game.level.lesson.stickerReward
        return game.copy(
            status = GameStatus.COMPLETED,
            completedAt = now,
            completedLessons = game.completedLessons + lessonId,
            stickersEarned = if (game.stickerCollected || game.currentStep == HabitStepMode.STICKER) {
                game.stickersEarned + sticker
            } else {
                game.stickersEarned
            },
            stickerCollected = true
        )
    }

    fun isWon(game: SchoolPlannerGame): Boolean = game.isCompleted

    fun optimalScore(game: SchoolPlannerGame): Int = 1

    fun canApplyHint(game: SchoolPlannerGame): Boolean {
        if (game.currentStep != HabitStepMode.QUIZ || !canAnswerQuiz(game)) return false
        val wrongOptions = (0 until SchoolPlannerLevel.OPTIONS_PER_QUIZ)
            .filter { it != game.level.lesson.quizCorrectIndex && it !in game.eliminatedQuizOptions }
        return wrongOptions.isNotEmpty()
    }

    fun applyHint(game: SchoolPlannerGame): SchoolPlannerGame {
        if (!canApplyHint(game)) return game
        val wrongToEliminate = (0 until SchoolPlannerLevel.OPTIONS_PER_QUIZ)
            .first { it != game.level.lesson.quizCorrectIndex && it !in game.eliminatedQuizOptions }
        return game.copy(
            eliminatedQuizOptions = game.eliminatedQuizOptions + wrongToEliminate,
            hintsUsed = game.hintsUsed + 1,
            lastPlayedAt = System.currentTimeMillis()
        )
    }

    fun formatP2PMove(action: String, payload: String = ""): String =
        if (payload.isEmpty()) action else "$action:$payload"

    fun parseP2PMove(payload: String): Pair<String, String>? {
        val parts = payload.split(":", limit = 2)
        return when (parts.size) {
            1 -> parts[0] to ""
            2 -> parts[0] to parts[1]
            else -> null
        }
    }

    fun applyRemoteMove(game: SchoolPlannerGame, payload: String): SchoolPlannerGame {
        val (action, data) = parseP2PMove(payload) ?: return game
        return when (action) {
            "story" -> nextStoryLine(game)
            "next" -> nextStep(game)
            "quiz" -> {
                val index = data.toIntOrNull() ?: return game
                selectQuizAnswer(game, index)
            }
            "sticker" -> collectSticker(game)
            else -> game
        }
    }

    fun botQuizAnswer(game: SchoolPlannerGame, accuracy: Float = 0.7f): Int? {
        if (!canAnswerQuiz(game)) return null
        val available = (0 until SchoolPlannerLevel.OPTIONS_PER_QUIZ)
            .filter { it !in game.eliminatedQuizOptions }
        if (available.isEmpty()) return null
        return if (kotlin.random.Random.nextFloat() < accuracy) {
            game.level.lesson.quizCorrectIndex
        } else {
            available.filter { it != game.level.lesson.quizCorrectIndex }.randomOrNull()
                ?: game.level.lesson.quizCorrectIndex
        }
    }
}
