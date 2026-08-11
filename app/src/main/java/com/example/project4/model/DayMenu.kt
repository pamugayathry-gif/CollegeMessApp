package com.example.project4.model

/**
 * Data class representing the full daily menu for a specific day of the week.
 */
data class DayMenu(
    val dayName: String,
    val meals: List<Food>
)
