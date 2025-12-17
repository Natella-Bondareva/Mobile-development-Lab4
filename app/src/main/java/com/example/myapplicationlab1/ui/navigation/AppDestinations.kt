package com.example.myapplicationlab1.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    First("Гороскоп", Icons.Default.Home),
    Second("Пам’ять", Icons.Default.Favorite),
    Third("ViewModel", Icons.Default.AccountBox),
}
