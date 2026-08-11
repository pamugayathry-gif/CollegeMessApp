package com.example.project4.model

import java.io.Serializable

/**
 * Data class representing a single meal item in the college mess menu.
 * Implements Serializable so it can be passed easily between Activities via Explicit Intent.
 */
data class Food(
    val id: Int,
    val day: String,
    val mealType: String,
    val foodName: String,
    val imageResId: Int,
    val timing: String,
    val ingredients: String,
    val protein: String,
    val carbs: String,
    val fats: String,
    val vitamins: String,
    val minerals: String,
    val benefits: String,
    var isFavorite: Boolean = false
) : Serializable
