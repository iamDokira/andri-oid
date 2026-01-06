package com.example.android_Ezhova.ui.activity// Navigation.kt
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Все экраны приложения которые есть
enum class Screen {
    MAIN,
    SEARCH,
    SETTINGS
}

// Компонент навигации
@Composable
fun PlaylistHost() {
    // Создаём контроллер навигации (т.е история переходов)
    val navController = rememberNavController()

    NavHost(
        navController = navController, // управление переходами
        startDestination = Screen.MAIN.name // стартовый экран
    ) {
        composable(Screen.MAIN.name) {
            MainScreen(
                // При нажатии Поиск переходим на экран поиска
                onSearchClick = { navController.navigateToSearch() },
                // Аналогично настройки
                onSettingsClick = { navController.navigateToSettings() }
            )
        }

        composable(Screen.SEARCH.name) {
            // При нажатии Назад возвращаемся назад
            SearchScreen(
                onBackClick = { navController.navigateUp() }
            )
        }

        composable(Screen.SETTINGS.name) {
            // При нажатии Назад возвращаемся назад
            SettingsScreen(
                onBackClick = { navController.navigateUp() }
            )
        }
    }
}

// Переход на экран поиска
fun NavController.navigateToSearch() {
    this.navigate(Screen.SEARCH.name)
}

// Переход на экран настроек
fun NavController.navigateToSettings() {
    this.navigate(Screen.SETTINGS.name)
}

// Переход на главный экран
fun NavController.navigateToMain() {
    this.navigate(Screen.MAIN.name) {
        popUpTo(Screen.MAIN.name) { inclusive = true }
    }
}