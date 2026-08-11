package com.example.project4.model

import com.example.project4.R

/**
 * SampleData object providing realistic college mess meals for all 7 days of the week.
 * Each day contains 4 unique meal sections: BREAKFAST, LUNCH, SNACKS, and DINNER.
 */
object SampleData {

    const val TIMING_BREAKFAST = "8:30 AM - 10:00 AM"
    const val TIMING_LUNCH = "12:30 PM - 2:30 PM"
    const val TIMING_SNACKS = "5:00 PM - 6:00 PM"
    const val TIMING_DINNER = "7:30 PM - 9:30 PM"

    fun getWeeklyMenu(): List<DayMenu> {
        return listOf(

            // MONDAY
            DayMenu(
                dayName = "Monday",
                meals = listOf(
                    Food(
                        id = 101, day = "Monday", mealType = "BREAKFAST",
                        foodName = "Pav Bhaji, Daliya, Milk, Tea, Banana/Egg, Bread Butter/Jam",
                        imageResId = R.drawable.mondaybreakfast,
                        timing = TIMING_BREAKFAST,
                        ingredients = "Pav, mixed vegetables, daliya, milk, tea, banana/egg, bread, butter, jam",
                        protein = "10g", carbs = "55g", fats = "10g",
                        vitamins = "Vitamin A, Vitamin C, B-Complex",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Provides carbohydrates, protein, vitamins and minerals for morning energy."
                    ),
                    Food(
                        id = 102, day = "Monday", mealType = "LUNCH",
                        foodName = "Spicy Chhola, Poori, Curd, Jeera Rice",
                        imageResId = R.drawable.mondaylunch,
                        timing = TIMING_LUNCH,
                        ingredients = "Chickpeas, spices, poori, curd, rice, cumin",
                        protein = "14g", carbs = "60g", fats = "14g",
                        vitamins = "Vitamin B6, Vitamin B12",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Chickpeas provide plant protein and fiber while curd provides calcium."
                    ),
                    Food(
                        id = 103, day = "Monday", mealType = "SNACKS",
                        foodName = "Maggi & Tea",
                        imageResId = R.drawable.mondaysnacks,
                        timing = TIMING_SNACKS,
                        ingredients = "Noodles, spices, vegetables, tea, milk",
                        protein = "5g", carbs = "35g", fats = "9g",
                        vitamins = "B-Complex, Vitamin A",
                        minerals = "Iron, Sodium",
                        benefits = "Quick source of carbohydrates and energy for the evening."
                    ),
                    Food(
                        id = 104, day = "Monday", mealType = "DINNER",
                        foodName = "Arhar Dal Fry, Aloo Gravy, Roti, Rice",
                        imageResId = R.drawable.mondaydinner,
                        timing = TIMING_DINNER,
                        ingredients = "Arhar dal, potato, tomato, spices, wheat roti, rice",
                        protein = "13g", carbs = "52g", fats = "7g",
                        vitamins = "Vitamin A, Vitamin C, B-Complex",
                        minerals = "Iron, Potassium, Magnesium",
                        benefits = "Balanced dinner providing protein from dal and carbohydrates from roti and rice."
                    )
                )
            ),

            // TUESDAY
            DayMenu(
                dayName = "Tuesday",
                meals = listOf(
                    Food(
                        id = 201, day = "Tuesday", mealType = "BREAKFAST",
                        foodName = "Medu Vada, Coconut Chutney, Sambar, Milk, Tea, Banana, Bread Butter/Jam",
                        imageResId = R.drawable.tuesdaybreakfast,
                        timing = TIMING_BREAKFAST,
                        ingredients = "Urad dal, coconut, vegetables, toor dal, milk, tea, banana, bread, butter, jam",
                        protein = "12g", carbs = "48g", fats = "9g",
                        vitamins = "Vitamin C, Vitamin B-Complex",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Good combination of protein, carbohydrates, calcium and essential vitamins."
                    ),
                    Food(
                        id = 202, day = "Tuesday", mealType = "LUNCH",
                        foodName = "Rajma Masala, Boondi Raita, Roti, Jeera Rice",
                        imageResId = R.drawable.tuesdaylunch,
                        timing = TIMING_LUNCH,
                        ingredients = "Kidney beans, tomato, spices, boondi, curd, wheat roti, rice, cumin",
                        protein = "15g", carbs = "58g", fats = "11g",
                        vitamins = "Vitamin B6, Vitamin C",
                        minerals = "Iron, Calcium, Potassium, Magnesium",
                        benefits = "Rajma is rich in plant protein and fiber while curd provides calcium."
                    ),
                    Food(
                        id = 203, day = "Tuesday", mealType = "SNACKS",
                        foodName = "Poha, Sauce, Tea",
                        imageResId = R.drawable.tuesdaysnacks,
                        timing = TIMING_SNACKS,
                        ingredients = "Flattened rice, onion, peanuts, spices, sauce, tea",
                        protein = "6g", carbs = "38g", fats = "6g",
                        vitamins = "Vitamin C, B-Complex",
                        minerals = "Iron, Magnesium, Potassium",
                        benefits = "Light evening snack providing carbohydrates, iron and some protein."
                    ),
                    Food(
                        id = 204, day = "Tuesday", mealType = "DINNER",
                        foodName = "Hakka Noodles, Manchurian, Fried Rice, Sauce, Schezwan Chutney",
                        imageResId = R.drawable.tuesdaydinner,
                        timing = TIMING_DINNER,
                        ingredients = "Noodles, vegetables, manchurian balls, rice, sauces, Schezwan chutney",
                        protein = "10g", carbs = "60g", fats = "12g",
                        vitamins = "Vitamin A, Vitamin C",
                        minerals = "Potassium, Iron, Sodium",
                        benefits = "Provides carbohydrates and vegetables for energy and nourishment."
                    )
                )
            ),

            // WEDNESDAY
            DayMenu(
                dayName = "Wednesday",
                meals = listOf(
                    Food(
                        id = 301, day = "Wednesday", mealType = "BREAKFAST",
                        foodName = "Spicy Matar Chhole, Matar Kulcha, Milk, Tea, Banana/Egg, Bread Butter/Jam",
                        imageResId = R.drawable.wednesdaybreakfast,
                        timing = TIMING_BREAKFAST,
                        ingredients = "Green peas, chickpeas, kulcha, milk, tea, banana/egg, bread, butter, jam",
                        protein = "14g", carbs = "55g", fats = "10g",
                        vitamins = "Vitamin C, Vitamin A, B-Complex",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Protein-rich breakfast with fiber, vitamins and minerals."
                    ),
                    Food(
                        id = 302, day = "Wednesday", mealType = "LUNCH",
                        foodName = "Mix Veg, Roti, Rice, Kala Chana Aloo",
                        imageResId = R.drawable.wednesdaylunch,
                        timing = TIMING_LUNCH,
                        ingredients = "Mixed vegetables, wheat roti, rice, black chickpeas, potato, spices",
                        protein = "13g", carbs = "55g", fats = "7g",
                        vitamins = "Vitamin A, Vitamin C, Vitamin K",
                        minerals = "Iron, Potassium, Magnesium",
                        benefits = "Provides fiber, plant protein and a variety of vitamins from vegetables."
                    ),
                    Food(
                        id = 303, day = "Wednesday", mealType = "SNACKS",
                        foodName = "Vada Pav, Chutney, Tea",
                        imageResId = R.drawable.wednesdaysnacks,
                        timing = TIMING_SNACKS,
                        ingredients = "Potato, gram flour, pav, chutney, tea",
                        protein = "5g", carbs = "38g", fats = "10g",
                        vitamins = "Vitamin C, B-Complex",
                        minerals = "Potassium, Iron",
                        benefits = "Provides quick carbohydrates and energy during the evening."
                    ),
                    Food(
                        id = 304, day = "Wednesday", mealType = "DINNER",
                        foodName = "Shahi Paneer, Roti, Jeera Rice, Mix Dal Fry, Jalebi/Kheer",
                        imageResId = R.drawable.wednesdaydinner,
                        timing = TIMING_DINNER,
                        ingredients = "Paneer, tomato gravy, cream, wheat roti, rice, cumin, mixed dal, jalebi/kheer",
                        protein = "16g", carbs = "62g", fats = "15g",
                        vitamins = "Vitamin A, Vitamin B12",
                        minerals = "Calcium, Iron, Phosphorus",
                        benefits = "Paneer and dal provide protein and calcium while rice and roti provide energy."
                    )
                )
            ),

            // THURSDAY
            DayMenu(
                dayName = "Thursday",
                meals = listOf(
                    Food(
                        id = 401, day = "Thursday", mealType = "BREAKFAST",
                        foodName = "Besan Chilla, Chutney, Banana, Egg, Milk, Tea, Bread Butter/Jam",
                        imageResId = R.drawable.thursdaybreakfast,
                        timing = TIMING_BREAKFAST,
                        ingredients = "Gram flour, vegetables, chutney, banana, egg, milk, tea, bread, butter, jam",
                        protein = "14g", carbs = "48g", fats = "9g",
                        vitamins = "Vitamin A, Vitamin C, B-Complex",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "High-protein breakfast with vitamins, minerals and healthy carbohydrates."
                    ),
                    Food(
                        id = 402, day = "Thursday", mealType = "LUNCH",
                        foodName = "Aloo Pyaz Bhujia, Kadhi, Rice, Roti",
                        imageResId = R.drawable.thursdaylunch,
                        timing = TIMING_LUNCH,
                        ingredients = "Potato, onion, gram flour, curd, spices, rice, wheat roti",
                        protein = "10g", carbs = "56g", fats = "8g",
                        vitamins = "Vitamin C, B-Complex",
                        minerals = "Calcium, Potassium, Iron",
                        benefits = "Provides carbohydrates, calcium and protein from kadhi."
                    ),
                    Food(
                        id = 403, day = "Thursday", mealType = "SNACKS",
                        foodName = "Chola Samosa, Imli Chutney, Tea",
                        imageResId = R.drawable.thursdaysnacks,
                        timing = TIMING_SNACKS,
                        ingredients = "Chickpeas, samosa pastry, potato, tamarind chutney, tea",
                        protein = "6g", carbs = "34g", fats = "10g",
                        vitamins = "Vitamin B6, Vitamin C",
                        minerals = "Iron, Potassium, Sodium",
                        benefits = "Chickpeas provide plant protein while the snack supplies evening energy."
                    ),
                    Food(
                        id = 404, day = "Thursday", mealType = "DINNER",
                        foodName = "Rajma Masala, Rice, Roti, Raita",
                        imageResId = R.drawable.thursdaydinner,
                        timing = TIMING_DINNER,
                        ingredients = "Kidney beans, tomato, spices, rice, wheat roti, curd",
                        protein = "15g", carbs = "55g", fats = "7g",
                        vitamins = "Vitamin B6, Vitamin C, B12",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Protein and fiber from rajma combined with calcium-rich raita."
                    )
                )
            ),

            // FRIDAY
            DayMenu(
                dayName = "Friday",
                meals = listOf(
                    Food(
                        id = 501, day = "Friday", mealType = "BREAKFAST",
                        foodName = "Idli Sambhar, Coconut Chutney, Banana/Egg, Bread Butter/Jam, Milk, Tea",
                        imageResId = R.drawable.fridaybreakfast,
                        timing = TIMING_BREAKFAST,
                        ingredients = "Rice, urad dal, toor dal, vegetables, coconut, banana/egg, bread, butter, jam, milk, tea",
                        protein = "13g", carbs = "50g", fats = "7g",
                        vitamins = "Vitamin C, Vitamin B12, B-Complex",
                        minerals = "Calcium, Iron, Potassium",
                        benefits = "Light fermented breakfast with protein, calcium and essential vitamins."
                    ),
                    Food(
                        id = 502, day = "Friday", mealType = "LUNCH",
                        foodName = "Aloo Pyaz Bhujia, Arhar Dal Fry, Roti, Rice",
                        imageResId = R.drawable.fridaylunch,
                        timing = TIMING_LUNCH,
                        ingredients = "Potato, onion, arhar dal, spices, wheat roti, rice",
                        protein = "13g", carbs = "55g", fats = "7g",
                        vitamins = "Vitamin C, Vitamin B-Complex",
                        minerals = "Iron, Potassium, Magnesium",
                        benefits = "Dal provides plant protein while rice and roti provide energy."
                    ),
                    Food(
                        id = 503, day = "Friday", mealType = "SNACKS",
                        foodName = "Chana Masala, Tea",
                        imageResId = R.drawable.fridaysnacks,
                        timing = TIMING_SNACKS,
                        ingredients = "Chickpeas, tomato, onion, spices, tea",
                        protein = "8g", carbs = "30g", fats = "5g",
                        vitamins = "Vitamin C, B-Complex",
                        minerals = "Iron, Magnesium, Potassium",
                        benefits = "Protein-rich evening snack with fiber and iron."
                    ),
                    Food(
                        id = 504, day = "Friday", mealType = "DINNER",
                        foodName = "Aloo Sabji, Poori, Black Masoor Dal, Rice",
                        imageResId = R.drawable.fridaydinner,
                        timing = TIMING_DINNER,
                        ingredients = "Potato, spices, poori, black masoor dal, rice",
                        protein = "13g", carbs = "58g", fats = "11g",
                        vitamins = "Vitamin C, Vitamin B-Complex",
                        minerals = "Iron, Potassium, Magnesium",
                        benefits = "Dal provides protein and iron while rice and poori provide energy."
                    )
                )
            ),

            // SATURDAY
            DayMenu(
                dayName = "Saturday",
                meals = listOf(
                    Food(
                        id = 601, day = "Saturday", mealType = "BREAKFAST",
                        foodName = "Paratha, White Rice, Sabji, Milk, Tea, Banana/Egg, Bread Butter/Jam",
                        imageResId = R.drawable.saturdaybreakfast,
                        timing = TIMING_BREAKFAST,
                        ingredients = "Wheat flour, rice, vegetables, milk, tea, banana/egg, bread, butter, jam",
                        protein = "12g", carbs = "58g", fats = "11g",
                        vitamins = "Vitamin A, Vitamin C, B-Complex",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Energy-rich breakfast providing carbohydrates, protein and essential minerals."
                    ),
                    Food(
                        id = 602, day = "Saturday", mealType = "LUNCH",
                        foodName = "Pindi Choley Bhature, Rice, Boondi Raita",
                        imageResId = R.drawable.saturdaylunch,
                        timing = TIMING_LUNCH,
                        ingredients = "Chickpeas, bhature, rice, boondi, curd, spices",
                        protein = "15g", carbs = "65g", fats = "15g",
                        vitamins = "Vitamin B6, Vitamin C",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Chickpeas provide plant protein and fiber while raita provides calcium."
                    ),
                    Food(
                        id = 603, day = "Saturday", mealType = "SNACKS",
                        foodName = "Good Day Biscuit, Tea",
                        imageResId = R.drawable.saturdaysnacks,
                        timing = TIMING_SNACKS,
                        ingredients = "Biscuits, wheat flour, sugar, butter, tea, milk",
                        protein = "3g", carbs = "30g", fats = "8g",
                        vitamins = "Small amounts of B vitamins",
                        minerals = "Calcium, Sodium",
                        benefits = "Simple evening snack providing quick energy."
                    ),
                    Food(
                        id = 604, day = "Saturday", mealType = "DINNER",
                        foodName = "Kala Chana Aloo, Arhar Dal Fry, Roti, Jeera Rice",
                        imageResId = R.drawable.saturdaydinner,
                        timing = TIMING_DINNER,
                        ingredients = "Black chickpeas, potato, arhar dal, wheat roti, rice, cumin",
                        protein = "16g", carbs = "55g", fats = "7g",
                        vitamins = "Vitamin B-Complex, Vitamin C",
                        minerals = "Iron, Potassium, Magnesium",
                        benefits = "Excellent combination of plant protein, fiber and complex carbohydrates."
                    )
                )
            ),

            // SUNDAY
            DayMenu(
                dayName = "Sunday",
                meals = listOf(
                    Food(
                        id = 701, day = "Sunday", mealType = "BREAKFAST",
                        foodName = "Uttapam, Sambhar, Coconut Chutney, Banana/Egg, Milk, Tea, Bread Butter/Jam",
                        imageResId = R.drawable.sundaybreakfast,
                        timing = TIMING_BREAKFAST,
                        ingredients = "Rice, urad dal, vegetables, sambhar, coconut, banana/egg, milk, bread, butter, jam",
                        protein = "13g", carbs = "50g", fats = "8g",
                        vitamins = "Vitamin C, Vitamin B12, B-Complex",
                        minerals = "Calcium, Iron, Potassium",
                        benefits = "Balanced breakfast with protein, calcium, vitamins and carbohydrates."
                    ),
                    Food(
                        id = 702, day = "Sunday", mealType = "LUNCH",
                        foodName = "Vegetable Biryani, Dal Makhni, Tawa Paratha, Raita",
                        imageResId = R.drawable.sundaylunch,
                        timing = TIMING_LUNCH,
                        ingredients = "Basmati rice, mixed vegetables, black lentils, butter, paratha, curd, spices",
                        protein = "15g", carbs = "65g", fats = "14g",
                        vitamins = "Vitamin A, Vitamin C, B-Complex",
                        minerals = "Iron, Calcium, Potassium",
                        benefits = "Complete Sunday meal with protein, vegetables, calcium and energy."
                    ),
                    Food(
                        id = 703, day = "Sunday", mealType = "SNACKS",
                        foodName = "Bhel, Chutney, Tea",
                        imageResId = R.drawable.sundaysnacks,
                        timing = TIMING_SNACKS,
                        ingredients = "Puffed rice, onion, tomato, chutney, coriander, tea",
                        protein = "4g", carbs = "32g", fats = "4g",
                        vitamins = "Vitamin C, Vitamin A",
                        minerals = "Iron, Potassium",
                        benefits = "Light evening snack with vegetables and quick carbohydrates."
                    ),
                    Food(
                        id = 704, day = "Sunday", mealType = "DINNER",
                        foodName = "Ice Cream, Jeera Rice, Roti, Kadhai Paneer, Punjabi Dal Tadka",
                        imageResId = R.drawable.sundaydinner,
                        timing = TIMING_DINNER,
                        ingredients = "Ice cream, rice, cumin, wheat roti, paneer, vegetables, dal, spices",
                        protein = "16g", carbs = "60g", fats = "15g",
                        vitamins = "Vitamin A, Vitamin B12",
                        minerals = "Calcium, Iron, Phosphorus",
                        benefits = "Protein-rich Sunday dinner with calcium from paneer and dairy."
                    )
                )
            )
        )
    }

    /**
     * Helper to retrieve menu for today based on day string (e.g. "Monday").
     */
    fun getMenuForDay(dayName: String): DayMenu {
        return getWeeklyMenu().firstOrNull { it.dayName.equals(dayName, ignoreCase = true) }
            ?: getWeeklyMenu()[0]
    }
}