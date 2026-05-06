package com.example.rooyajelassi.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.rooyajelassi.R

@Composable
fun MainGameplayScreen(
    uiState: GameUiState,
    onAnswerSelected: (Int) -> Unit,
    onSkip: () -> Unit,
    onSubmit: () -> Unit,
    settings: AppSettings
) {
    val question = uiState.currentQuestion ?: return
    val correctText = stringResource(question.options[question.correctAnswerIndex])

    val context = LocalContext.current
    val soundManager = remember { SoundManager(context) }

    DisposableEffect(Unit) {
        onDispose { soundManager.release() }
    }

    LaunchedEffect(uiState.showAnswerFeedback) {
        if (uiState.showAnswerFeedback && settings.soundEnabled) {
            if (uiState.isAnswerCorrect) {
                soundManager.playCorrect()
            } else {
                soundManager.playWrong()
            }
        }
    }

    LazyColumn(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                text = stringResource(R.string.question_count, uiState.currentQuestionCount, uiState.totalQuestions),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = stringResource(R.string.time_left, uiState.timeLeft),
                style = MaterialTheme.typography.bodyMedium
            )
        }

        item {
            Image(
                painter = painterResource(id = question.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 260.dp)
            )
            Text(
                text = stringResource(R.string.source_wiki),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        item {
            Text(
                text = stringResource(question.questionText),
                style = MaterialTheme.typography.titleMedium
            )
        }

        items(question.options.size) { index ->
            val selected = uiState.selectedAnswerIndex == index
            OutlinedButton(
                onClick = { onAnswerSelected(index) },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.showAnswerFeedback,
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (selected) MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface
                )
            ) {
                Text(text = "${optionLabel(index)}  ${stringResource(question.options[index])}")
            }
        }

        item {
            Button(
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState.selectedAnswerIndex != null && !uiState.showAnswerFeedback
            ) {
                Text(text = stringResource(R.string.submit_answer))
            }
        }

        if (uiState.showAnswerFeedback) {
            item {
                if (uiState.isAnswerCorrect) {
                    Text(
                        text = stringResource(R.string.correct_points),
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Text(
                        text = stringResource(R.string.incorrect),
                        color = MaterialTheme.colorScheme.error
                    )
                    Text(
                        text = stringResource(R.string.correct_answer, correctText),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = stringResource(question.keyFact),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            OutlinedButton(
                onClick = onSkip,
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.showAnswerFeedback
            ) {
                Text(text = stringResource(R.string.skip))
            }
        }
    }
}

private fun optionLabel(index: Int): String {
    return when (index) {
        0 -> "A"
        1 -> "B"
        2 -> "C"
        else -> "D"
    }
}