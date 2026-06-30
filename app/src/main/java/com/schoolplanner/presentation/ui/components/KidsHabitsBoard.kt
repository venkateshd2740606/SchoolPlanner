package com.schoolplanner.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.schoolplanner.R
import com.schoolplanner.domain.model.HabitCategory
import com.schoolplanner.domain.model.HabitStepMode
import com.schoolplanner.domain.model.SchoolPlannerGame

private val cardColors = listOf(
    Color(0xFFFF6B6B), Color(0xFF4ECDC4), Color(0xFFFFE66D),
    Color(0xFF95E1D3), Color(0xFFA29BFE), Color(0xFFFF9FF3)
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SchoolPlannerBoard(
    game: SchoolPlannerGame,
    reducedMotion: Boolean,
    onNextStoryLine: () -> Unit,
    onNextStep: () -> Unit,
    onQuizAnswer: (Int) -> Unit,
    onCollectSticker: () -> Unit,
    modifier: Modifier = Modifier
) {
    val step = game.currentStep ?: return
    val progress = (game.currentStepIndex + 1f) / game.level.stepCount
    val cardColor = cardColors[game.level.lesson.id % cardColors.size]
    val categoryLabel = if (game.level.lesson.category == HabitCategory.HABIT) "Habit" else "Safety"
    val boardDescription = stringResource(R.string.color_sort)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
            .semantics { contentDescription = boardDescription },
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        StickerBanner(game)

        LinearProgressIndicator(
            progress = { progress.coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
            color = cardColor,
        )

        Text(
            text = stringResource(R.string.step_progress, game.currentStepIndex + 1, game.level.stepCount),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "$categoryLabel • ${game.level.lesson.title}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        when (step) {
            HabitStepMode.STORY -> StoryStep(game, cardColor, onNextStoryLine, onNextStep)
            HabitStepMode.QUIZ -> QuizStep(game, cardColor, onQuizAnswer)
            HabitStepMode.STICKER -> StickerStep(game, cardColor, onCollectSticker)
        }

        Spacer(Modifier.height(8.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StickerBanner(game: SchoolPlannerGame) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "⭐ My Stickers (${game.stickersEarned.size})",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            if (game.stickersEarned.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    game.stickersEarned.forEach { sticker ->
                        Text(text = sticker, fontSize = 28.sp)
                    }
                }
            } else {
                Text(
                    text = "Complete lessons to earn stickers!",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun StoryStep(
    game: SchoolPlannerGame,
    cardColor: Color,
    onNextStoryLine: () -> Unit,
    onNextStep: () -> Unit
) {
    val lesson = game.level.lesson
    val lineIndex = game.currentStoryLineIndex
    val line = game.currentStoryLine ?: lesson.storyLines.first()
    val atLastLine = lineIndex >= lesson.storyLines.lastIndex

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = lesson.emoji, fontSize = 64.sp)
            Text(
                text = line,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                lineHeight = 30.sp
            )
            Text(
                text = "Page ${lineIndex + 1} of ${lesson.storyLines.size}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }

    Button(
        onClick = if (atLastLine) onNextStep else onNextStoryLine,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        colors = ButtonDefaults.buttonColors(containerColor = cardColor),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = if (atLastLine) stringResource(R.string.tap_next) else "Next Page →",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun QuizStep(game: SchoolPlannerGame, cardColor: Color, onQuizAnswer: (Int) -> Unit) {
    val lesson = game.level.lesson
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = stringResource(R.string.quiz_mode_title),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = cardColor.copy(alpha = 0.2f)
        ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(lesson.emoji, fontSize = 48.sp)
                Text(
                    lesson.quizQuestion,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            }
        }
        lesson.quizOptions.forEachIndexed { index, option ->
            val eliminated = index in game.eliminatedQuizOptions
            val wasAnswered = game.quizAnswered || game.awaitingAdvance
            val selected = game.quizSelectedIndex == index
            val isCorrect = index == lesson.quizCorrectIndex
            val showResult = game.awaitingAdvance && selected

            val bg = when {
                showResult && isCorrect -> MaterialTheme.colorScheme.primaryContainer
                showResult && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                eliminated -> MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
                else -> cardColors[index % cardColors.size].copy(alpha = 0.35f)
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(bg)
                    .border(2.dp, cardColor.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                    .clickable(enabled = !eliminated && !wasAnswered) { onQuizAnswer(index) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (eliminated) "— $option" else option,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = if (eliminated) {
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
            }
        }
        if (game.awaitingAdvance && game.lastAnswerCorrect == true) {
            Text(
                text = "Great job! ✓",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun StickerStep(game: SchoolPlannerGame, cardColor: Color, onCollectSticker: () -> Unit) {
    val lesson = game.level.lesson
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("🎉 Lesson Complete!", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("You earned a sticker:", fontSize = 20.sp)
            Text(text = lesson.stickerReward, fontSize = 80.sp)
            Text(
                text = lesson.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
        }
    }
    if (!game.stickerCollected) {
        Button(
            onClick = onCollectSticker,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = cardColor),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Collect Sticker! ⭐", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun GameStatChip(label: String, value: String, modifier: Modifier = Modifier) {
    Text(
        text = "$label: $value",
        style = MaterialTheme.typography.labelLarge,
        modifier = modifier
    )
}
