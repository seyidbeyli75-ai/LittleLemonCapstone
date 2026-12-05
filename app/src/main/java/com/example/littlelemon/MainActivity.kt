package com.example.littlelemon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sampleMenu = listOf(
            MenuItemDish(
                id = 1,
                title = "Greek Salad",
                description = "The famous greek salad of crispy lettuce, peppers, olives and our Chicago style feta cheese.",
                price = 12.99,
                category = "Starters",
                imageRes = R.drawable.greek_salad
            ),
            MenuItemDish(
                id = 2,
                title = "Bruschetta",
                description = "Our Bruschetta is made from grilled bread that has been smeared with garlic and seasoned with salt and olive oil.",
                price = 7.99,
                category = "Starters",
                imageRes = R.drawable.bruschetta
            ),
            MenuItemDish(
                id = 3,
                title = "Grilled Pasta",
                description = "Traditional Mediterranean pasta served with herbs and olive oil.",
                price = 15.50,
                category = "Mains",
                imageRes = R.drawable.pasta
            ),
            MenuItemDish(
                id = 4,
                title = "Lemon Dessert",
                description = "This comes straight from grandma's recipe book, every last ingredient has been sourced.",
                price = 6.50,
                category = "Desserts",
                imageRes = R.drawable.lemon_dessert
            )
        )

        setContent {
            MaterialTheme {
                Surface {
                    AppNavigation(menuItems = sampleMenu)
                }
            }
        }
    }
}