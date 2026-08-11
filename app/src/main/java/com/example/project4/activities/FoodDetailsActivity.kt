package com.example.project4.activities

import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.project4.R
import com.example.project4.database.AppDatabase
import com.example.project4.database.FavouriteFood
import com.example.project4.databinding.ActivityFoodDetailsBinding
import com.example.project4.model.Food
import com.example.project4.repository.FavouriteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * FoodDetailsActivity displays comprehensive nutritional breakdown and health benefits for a selected food.
 * Demonstrates: Receiving Explicit Intent extras, Room Database operations, and Coroutines.
 */
class FoodDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodDetailsBinding
    private lateinit var repository: FavouriteRepository
    private var currentFood: Food? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFoodDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dao = AppDatabase.getDatabase(this).favouriteFoodDao()
        repository = FavouriteRepository(dao)

        setSupportActionBar(binding.detailToolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.detailToolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(binding.detailToolbar) { _, insets ->
            val statusBarInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars())
            binding.detailToolbar.setPadding(0, statusBarInsets.top, 0, 0)
            insets
        }

        // RECEIVE EXPLICIT INTENT EXTRAS (#16)
        currentFood = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("EXTRA_FOOD", Food::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("EXTRA_FOOD") as? Food
        }

        currentFood?.let { food ->
            displayFoodDetails(food)
            checkFavouriteStatus(food.id)
        } ?: run {
            Toast.makeText(this, "Error loading food details", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun displayFoodDetails(food: Food) {
        binding.collapsingToolbar.title = food.foodName
        binding.tvDetailFoodName.text = food.foodName
        binding.tvDetailMealType.text = food.mealType
        binding.tvDetailTiming.text = "Time: ${food.timing}"
        binding.ivDetailFoodImage.setImageResource(food.imageResId)

        binding.tvDetailIngredients.text = food.ingredients
        binding.tvDetailProtein.text = food.protein
        binding.tvDetailCarbs.text = food.carbs
        binding.tvDetailFats.text = food.fats
        binding.tvDetailVitamins.text = food.vitamins
        binding.tvDetailMinerals.text = food.minerals
        binding.tvDetailBenefits.text = food.benefits

        binding.cbDetailFavorite.setOnCheckedChangeListener { _, isChecked ->
            food.isFavorite = isChecked
            lifecycleScope.launch(Dispatchers.IO) {
                if (isChecked) {
                    val fav = FavouriteFood(
                        foodId = food.id,
                        foodName = food.foodName,
                        mealType = food.mealType,
                        timing = food.timing,
                        day = food.day,
                        imageResId = food.imageResId
                    )
                    repository.insert(fav)
                } else {
                    repository.deleteById(food.id)
                }
                withContext(Dispatchers.Main) {
                    val msg = if (isChecked) "${food.foodName} added to Favourites! ❤️" else "${food.foodName} removed from Favourites"
                    Toast.makeText(this@FoodDetailsActivity, msg, Toast.LENGTH_SHORT).show()
                    binding.cbDetailFavorite.setButtonDrawable(if (isChecked) R.drawable.ic_favorite else R.drawable.ic_favorite_border)
                }
            }
        }
    }

    private fun checkFavouriteStatus(foodId: Int) {
        lifecycleScope.launch(Dispatchers.IO) {
            val isFav = repository.isFavourite(foodId)
            withContext(Dispatchers.Main) {
                binding.cbDetailFavorite.isChecked = isFav
                binding.cbDetailFavorite.setButtonDrawable(if (isFav) R.drawable.ic_favorite else R.drawable.ic_favorite_border)
            }
        }
    }
}
