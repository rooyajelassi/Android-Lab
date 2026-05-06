package com.example.rooyajelassi.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rooyajelassi.R
import com.example.rooyajelassi.data.Difficulty
import com.example.rooyajelassi.ui.theme.YourAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DifficultySettingsScreen(
    onDifficultySelected: (Difficulty) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.difficulty_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.Bolt, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                DifficultyCard(
                    icon = Icons.Filled.Star,
                    title = stringResource(R.string.difficulty_easy),
                    subtitle = stringResource(R.string.diff_easy_desc),
                    time = stringResource(R.string.diff_easy_time),
                    onPlay = { onDifficultySelected(Difficulty.EASY) }
                )
            }
            item {
                DifficultyCard(
                    icon = Icons.Filled.Bolt,
                    title = stringResource(R.string.difficulty_medium),
                    subtitle = stringResource(R.string.diff_medium_desc),
                    time = stringResource(R.string.diff_medium_time),
                    onPlay = { onDifficultySelected(Difficulty.MEDIUM) }
                )
            }
            item {
                DifficultyCard(
                    icon = Icons.Filled.LocalFireDepartment,
                    title = stringResource(R.string.difficulty_hard),
                    subtitle = stringResource(R.string.diff_hard_desc),
                    time = stringResource(R.string.diff_hard_time),
                    onPlay = { onDifficultySelected(Difficulty.HARD) }
                )
            }
        }
    }
}

@Composable
private fun DifficultyCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    time: String,
    onPlay: () -> Unit
) {
    Card {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null)
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium)
            Text(text = time, style = MaterialTheme.typography.bodyMedium)
            Button(onClick = onPlay) {
                Text(text = stringResource(R.string.play))
            }
        }
    }
}

@Preview(showBackground = true, name = "Difficulty")
@Composable
fun DifficultyPreview() {
    YourAppTheme {
        DifficultySettingsScreen(onDifficultySelected = {}, onBack = {})
    }
}