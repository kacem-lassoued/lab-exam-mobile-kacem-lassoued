package com.example.projetmobilekacemlassoued.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.projetmobilekacemlassoued.ui.screens.*
import com.example.projetmobilekacemlassoued.viewmodel.QuizViewModel

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object MainMenu : Screen("main_menu")
    object CategorySelection : Screen("category_selection")
    object Difficulty : Screen("difficulty")
    object Quiz : Screen("quiz")
    object Results : Screen("results")
}

@Composable
fun AppNavigation(navController: NavHostController) {
    val viewModel: QuizViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(onNext = {
                navController.navigate(Screen.MainMenu.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.MainMenu.route) {
            MainMenuScreen(onStartClick = {
                navController.navigate(Screen.CategorySelection.route)
            })
        }
        composable(Screen.CategorySelection.route) {
            CategorySelectionScreen(
                onCategorySelected = { category ->
                    viewModel.selectCategory(category)
                    navController.navigate(Screen.Difficulty.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Difficulty.route) {
            DifficultyScreen(
                onDifficultySelected = { difficulty ->
                    viewModel.selectDifficulty(difficulty)
                    viewModel.startQuiz()
                    navController.navigate(Screen.Quiz.route)
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Quiz.route) {
            QuizScreen(
                viewModel = viewModel,
                onGameOver = {
                    navController.navigate(Screen.Results.route) {
                        popUpTo(Screen.Quiz.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Results.route) {
            ResultsScreen(
                viewModel = viewModel,
                onRestart = {
                    viewModel.resetQuiz()
                    navController.navigate(Screen.MainMenu.route) {
                        popUpTo(Screen.Results.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
