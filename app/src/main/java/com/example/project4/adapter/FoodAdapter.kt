package com.example.project4.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.project4.R
import com.example.project4.databinding.ItemFoodBinding
import com.example.project4.model.Food

/**
 * RecyclerView Adapter for displaying food meal cards on Home and Weekly Day Menu screens.
 * Uses ViewBinding (ItemFoodBinding) for clean UI access without findViewById.
 */
class FoodAdapter(
    private var foods: List<Food>,
    private val onFoodClick: (Food) -> Unit,
    private val onFavoriteToggle: (Food, Boolean) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    inner class FoodViewHolder(val binding: ItemFoodBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = foods[position]
        val context = holder.itemView.context // Demonstrating Context retrieval from View

        with(holder.binding) {
            tvMealType.text = food.mealType
            tvFoodName.text = food.foodName
            tvTiming.text = "Time: ${food.timing}"
            ivFood.setImageResource(food.imageResId)

            // Remove listener before changing checked state to avoid triggering during scroll reuse
            cbFavorite.setOnCheckedChangeListener(null)
            cbFavorite.isChecked = food.isFavorite

            // Highlight card background if item is a favourite
            if (food.isFavorite) {
                cardFood.setCardBackgroundColor(ContextCompat.getColor(context, R.color.fav_highlight))
                cbFavorite.setButtonDrawable(R.drawable.ic_favorite)
            } else {
                cardFood.setCardBackgroundColor(ContextCompat.getColor(context, R.color.card_bg))
                cbFavorite.setButtonDrawable(R.drawable.ic_favorite_border)
            }

            // Click meal card -> Open FoodDetailsActivity
            root.setOnClickListener {
                onFoodClick(food)
            }

            // Click favourite checkbox -> Toggle Room database state
            cbFavorite.setOnCheckedChangeListener { _, isChecked ->
                food.isFavorite = isChecked
                if (isChecked) {
                    cardFood.setCardBackgroundColor(ContextCompat.getColor(context, R.color.fav_highlight))
                    cbFavorite.setButtonDrawable(R.drawable.ic_favorite)
                    Toast.makeText(context, "${food.foodName} added to Favourites! ❤️", Toast.LENGTH_SHORT).show()
                } else {
                    cardFood.setCardBackgroundColor(ContextCompat.getColor(context, R.color.card_bg))
                    cbFavorite.setButtonDrawable(R.drawable.ic_favorite_border)
                    Toast.makeText(context, "${food.foodName} removed from Favourites", Toast.LENGTH_SHORT).show()
                }
                onFavoriteToggle(food, isChecked)
            }
        }
    }

    override fun getItemCount(): Int = foods.size

    fun updateList(newFoods: List<Food>) {
        foods = newFoods
        notifyDataSetChanged()
    }
}
