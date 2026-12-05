package com.example.littlelemon

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    menuItems: List<MenuItemDish>,
    onProfileClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    val categories = listOf("Starters", "Mains", "Desserts", "Drinks")

    val filteredItems = menuItems.filter { item ->
        val matchesCategory = selectedCategory == null ||
                item.category.equals(selectedCategory, ignoreCase = true)
        val matchesSearch = searchQuery.isBlank() ||
                item.title.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // 1. Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("LITTLE LEMON", style = MaterialTheme.typography.titleLarge)
            Button(onClick = onProfileClick) {
                Text("Profile")
            }
        }

        // 2. Hero
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Little Lemon", style = MaterialTheme.typography.headlineMedium)
            Text("Chicago", style = MaterialTheme.typography.titleMedium)
            Text(
                text = "We are a family owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",
                style = MaterialTheme.typography.bodyMedium
            )
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Enter search phrase") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // 3. Menu Breakdown
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text("ORDER FOR DELIVERY!", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(categories) { category ->
                    val isSelected = selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedCategory = if (isSelected) null else category
                        },
                        label = { Text(category) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 4. Food Menu List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredItems, key = { it.id }) { dish ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 12.dp)
                    ) {
                        Text(dish.title, style = MaterialTheme.typography.titleMedium)
                        Text(
                            dish.description,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 2
                        )
                        Text("$${dish.price}", style = MaterialTheme.typography.labelLarge)
                    }
                    Image(
                        painter = painterResource(id = dish.imageRes),
                        contentDescription = dish.title,
                        modifier = Modifier.size(72.dp)
                    )
                }
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}