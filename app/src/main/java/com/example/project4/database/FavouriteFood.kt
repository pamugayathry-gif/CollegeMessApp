package com.example.project4.database

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity representing a food item marked as favourite by the user.
 * Stored persistently in SQLite via Room.
 */
@Entity(tableName = "favourite_foods")
data class FavouriteFood(
    @PrimaryKey val foodId: Int,
    val foodName: String,
    val mealType: String,
    val timing: String,
    val day: String,
    val imageResId: Int,
    val addedTimestamp: Long = System.currentTimeMillis()
)
