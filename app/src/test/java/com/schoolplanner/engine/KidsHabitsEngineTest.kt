package com.schoolplanner.engine

import com.schoolplanner.domain.model.Difficulty
import com.schoolplanner.domain.model.GameStatus
import com.schoolplanner.domain.model.HabitStepMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SchoolPlannerEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(SchoolPlannerEngine.validateLevel(level))
    }

    @Test
    fun nextStoryLine_advancesThroughStory() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = SchoolPlannerEngine.createInitialGame(level)
        assertEquals(0, game.currentStoryLineIndex)
        game = SchoolPlannerEngine.nextStoryLine(game)
        assertEquals(1, game.currentStoryLineIndex)
    }

    @Test
    fun nextStep_advancesFromStoryToQuiz() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = SchoolPlannerEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) {
            game = SchoolPlannerEngine.nextStoryLine(game)
        }
        game = SchoolPlannerEngine.nextStep(game)
        assertEquals(HabitStepMode.QUIZ, game.currentStep)
    }

    @Test
    fun selectQuizAnswer_correctAdvancesToSticker() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = SchoolPlannerEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = SchoolPlannerEngine.nextStoryLine(game) }
        game = SchoolPlannerEngine.nextStep(game)
        game = SchoolPlannerEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        assertTrue(game.lastAnswerCorrect == true)
        game = SchoolPlannerEngine.nextStep(game)
        assertEquals(HabitStepMode.STICKER, game.currentStep)
    }

    @Test
    fun collectSticker_completesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = SchoolPlannerEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = SchoolPlannerEngine.nextStoryLine(game) }
        game = SchoolPlannerEngine.nextStep(game)
        game = SchoolPlannerEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        game = SchoolPlannerEngine.nextStep(game)
        game = SchoolPlannerEngine.collectSticker(game)
        assertTrue(game.isCompleted)
        assertTrue(game.stickersEarned.contains(level.lesson.stickerReward))
    }

    @Test
    fun habitBank_hasAtLeast12Lessons() {
        assertTrue(HabitBank.all.size >= 12)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = SchoolPlannerGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(SchoolPlannerEngine.validateLevel(level))
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = SchoolPlannerEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = SchoolPlannerEngine.nextStoryLine(game) }
        game = SchoolPlannerEngine.nextStep(game)
        assertTrue(SchoolPlannerEngine.canApplyHint(game))
        val hinted = SchoolPlannerEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.lesson.quizCorrectIndex))
    }
}
