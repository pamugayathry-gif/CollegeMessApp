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
import com.example.project4.databinding.FragmentDayMenuBinding
import com.example.project4.model.Food
import com.example.project4.model.SampleData
import com.example.project4.repository.FavouriteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * DayMenuFragment represents a single daily page in the ViewPager2 weekly menu.
 */
class DayMenuFragment : Fragment() {

    private var _binding: FragmentDayMenuBinding? = null
    private val binding get() = _binding!!

    private var dayName: String = "Monday"
    private lateinit var repository: FavouriteRepository
    private lateinit var foodAdapter: FoodAdapter
    private var dayMeals: List<Food> = emptyList()

    companion object {
        private const val ARG_DAY_NAME = "arg_day_name"

        fun newInstance(dayName: String): DayMenuFragment {
            val fragment = DayMenuFragment()
            val args = Bundle()
            args.putString(ARG_DAY_NAME, dayName)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dayName = arguments?.getString(ARG_DAY_NAME) ?: "Monday"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDayMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = AppDatabase.getDatabase(requireContext()).favouriteFoodDao()
        repository = FavouriteRepository(dao)

        binding.tvDayTitle.text = "$dayName Menu"

        val dayMenu = SampleData.getMenuForDay(dayName)
        dayMeals = dayMenu.meals

        foodAdapter = FoodAdapter(
            foods = dayMeals,
            onFoodClick = { food ->
                // EXPLICIT INTENT: Open FoodDetailsActivity with food details
                val intent = Intent(requireActivity(), FoodDetailsActivity::class.java).apply {
                    putExtra("EXTRA_FOOD", food)
                }
                startActivity(intent)
            },
            onFavoriteToggle = { food, isFavorite ->
                // ROOM DATABASE & COROUTINES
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

        binding.rvDayMenu.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = foodAdapter
        }

        observeFavourites()
    }

    private fun observeFavourites() {
        repository.allFavourites.observe(viewLifecycleOwner) { favList ->
            val favIds = favList.map { it.foodId }.toSet()
            dayMeals.forEach { food ->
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
