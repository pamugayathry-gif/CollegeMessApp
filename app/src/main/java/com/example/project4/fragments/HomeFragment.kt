package com.example.project4.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.project4.activities.FoodDetailsActivity
import com.example.project4.adapter.FoodAdapter
import com.example.project4.database.AppDatabase
import com.example.project4.database.FavouriteFood
import com.example.project4.databinding.FragmentHomeBinding
import com.example.project4.model.Food
import com.example.project4.model.SampleData
import com.example.project4.repository.FavouriteRepository
import com.example.project4.utils.SharedPreferencesHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * HomeFragment displays:
 * 1. Time-based greeting with logged-in user name
 * 2. Today's full menu (Breakfast, Lunch, Snacks, Dinner)
 * 3. Interactive favourite checkboxes synced with Room Database
 */
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var prefsHelper: SharedPreferencesHelper
    private lateinit var repository: FavouriteRepository
    private lateinit var foodAdapter: FoodAdapter
    private var todayFoodsList: List<Food> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Demonstrating Context inside Fragment: requireContext()
        prefsHelper = SharedPreferencesHelper(requireContext())
        val dao = AppDatabase.getDatabase(requireContext()).favouriteFoodDao()
        repository = FavouriteRepository(dao)

        setupGreeting()
        setupTodayMenu()
        observeFavourites()
    }

    /**
     * TIME-BASED GREETING LOGIC:
     * Calculates time of day using Calendar.HOUR_OF_DAY.
     * Before 12 PM -> Morning 🌞
     * 12 PM - 5 PM -> Afternoon ☀️
     * 5 PM onwards -> Evening 🌙
     */
    private fun setupGreeting() {
        val userName = prefsHelper.getUserName()
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)

        val greetingText = when {
            hour < 12 -> "Good Morning, $userName! 🌞"
            hour in 12..16 -> "Good Afternoon, $userName! ☀️"
            else -> "Good Evening, $userName! 🌙"
        }

        binding.tvGreeting.text = greetingText

        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.ENGLISH)
        binding.tvTodayDate.text = "Today\'s Schedule • ${dateFormat.format(Date())}"
    }

    private fun setupTodayMenu() {
        val dayFormat = SimpleDateFormat("EEEE", Locale.ENGLISH)
        val currentDay = dayFormat.format(Date())

        val dayMenu = SampleData.getMenuForDay(currentDay)
        todayFoodsList = dayMenu.meals

        foodAdapter = FoodAdapter(
            foods = todayFoodsList,
            onFoodClick = { food ->
                // EXPLICIT INTENT: Pass food object to FoodDetailsActivity
                val intent = Intent(requireActivity(), FoodDetailsActivity::class.java).apply {
                    putExtra("EXTRA_FOOD", food)
                }
                startActivity(intent)
            },
            onFavoriteToggle = { food, isFavorite ->
                // ROOM DATABASE & COROUTINES: Update favourite state in background
                lifecycleScope.launch(Dispatchers.IO) {
                    if (isFavorite) {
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
                }
            }
        )

        binding.rvTodayMenu.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = foodAdapter
        }
    }

    private fun observeFavourites() {
        repository.allFavourites.observe(viewLifecycleOwner) { favList ->
            val favIds = favList.map { it.foodId }.toSet()
            todayFoodsList.forEach { food ->
                food.isFavorite = favIds.contains(food.id)
            }
            foodAdapter.notifyDataSetChanged()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
