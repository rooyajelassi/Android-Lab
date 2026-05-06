package com.example.rooyajelassi.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rooyajelassi.data.Difficulty
import com.example.rooyajelassi.ui.theme.YourAppTheme
import kotlinx.coroutines.delay
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel

object Routes {
    const val Splash = "splash"
    const val Menu = "menu"
    const val Category = "category"
    const val Difficulty = "difficulty"
    const val Settings = "settings"
    const val Quiz = "quiz"
    const val Result = "result"
}

@Composable
fun GameAppRoot() {
    var settings by remember { mutableStateOf(AppSettings()) }

    YourAppTheme(darkTheme = settings.darkModeEnabled) {
        GameApp(
            settings = settings,
            onSettingsChange = { settings = it }
        )
    }
}

@Composable
fun GameApp(
    settings: AppSettings,
    onSettingsChange: (AppSettings) -> Unit
) {
    val navController = rememberNavController()
    val viewModel: GameViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val uiState by viewModel.uiState.collectAsState()

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen()
            LaunchedEffect(Unit) {
                delay(2000)
                navController.navigate(Routes.Menu) { popUpTo(Routes.Splash) { inclusive = true } }
            }
        }

        composable(Routes.Menu) {
            MainMenuScreen(
                onStartClick = { navController.navigate(Routes.Category) },
                onSettingsClick = { navController.navigate(Routes.Settings) }
            )
        }

        composable(Routes.Category) {
            CategorySelectionScreen(
                onIslamicSelected = { navController.navigate(Routes.Difficulty) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.Difficulty) {
            DifficultySettingsScreen(
                onDifficultySelected = { difficulty ->
                    viewModel.startGame(difficulty)
                    navController.navigate(Routes.Quiz)
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.Settings) {
            SettingsScreen(
                settings = settings,
                onSettingsChange = onSettingsChange,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.Quiz) {
            MainGameplayScreen(
                uiState = uiState,
                onAnswerSelected = viewModel::selectAnswer,
                onSubmit = viewModel::submitAnswer,
                onSkip = viewModel::skipQuestion,
                settings = settings
            )
            if (uiState.isGameOver) {
                val score = uiState.score
                val total = uiState.totalQuestions
                navController.navigate("${Routes.Result}/$score/$total") {
                    popUpTo(Routes.Quiz) { inclusive = true }
                }
            }
        }

        composable(
            route = "${Routes.Result}/{score}/{total}",
            arguments = listOf(
                navArgument("score") { type = NavType.IntType },
                navArgument("total") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val score = backStackEntry.arguments?.getInt("score") ?: 0
            val total = backStackEntry.arguments?.getInt("total") ?: 0
            QuizResultScreen(
                score = score,
                totalQuestions = total,
                onPlayAgain = { navController.navigate(Routes.Menu) { popUpTo(Routes.Result) { inclusive = true } } }
            )
        }
    }
}