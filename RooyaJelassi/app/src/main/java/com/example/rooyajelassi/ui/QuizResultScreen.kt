package com.example.rooyajelassi.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.rooyajelassi.R

@Composable
fun QuizResultScreen(
    score: Int,
    totalQuestions: Int,
    onPlayAgain: () -> Unit
) {
    val maxScore = totalQuestions * 10
    val percentage = if (maxScore == 0) 0 else (score * 100 / maxScore)

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = stringResource(R.string.result_title), style = MaterialTheme.typography.headlineMedium)
        Text(text = stringResource(R.string.result_score, score, maxScore))
        Text(text = stringResource(R.string.result_percent, percentage))
        Text(text = stringResource(R.string.result_message))
        Button(onClick = onPlayAgain) {
            Text(text = stringResource(R.string.play_again))
        }
    }
}