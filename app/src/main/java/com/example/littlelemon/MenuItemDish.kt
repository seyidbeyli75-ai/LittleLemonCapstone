package com.example.littlelemon

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Profile : Screen("profile")
}

data class MenuItemDish(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val imageRes: Int
)