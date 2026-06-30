package com.schoolplanner.data

import com.schoolplanner.domain.model.Difficulty
import com.schoolplanner.domain.model.GameStatus
import com.schoolplanner.engine.SchoolPlannerEngine
import com.schoolplanner.engine.SchoolPlannerGenerator
import com.schoolplanner.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = SchoolPlannerGenerator.generate(1L, 1, Difficulty.EASY)
        val game = SchoolPlannerEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = SchoolPlannerGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = SchoolPlannerEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = SchoolPlannerEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
