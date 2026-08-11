package com.example.project4.adapter

import android.content.ClipData
import android.content.ClipDescription
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.project4.database.FavouriteFood
import com.example.project4.databinding.ItemFavouriteBinding

/**
 * RecyclerView Adapter for Favourite Foods in AccountFragment.
 * Implements Android Drag and Drop (startDragAndDrop / OnTouchListener / ClipData).
 */
class FavouriteAdapter(
    private var favourites: List<FavouriteFood>,
    private val onRemoveClick: (FavouriteFood) -> Unit
) : RecyclerView.Adapter<FavouriteAdapter.FavouriteViewHolder>() {

    inner class FavouriteViewHolder(val binding: ItemFavouriteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavouriteViewHolder {
        val binding = ItemFavouriteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FavouriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavouriteViewHolder, position: Int) {
        val fav = favourites[position]
        with(holder.binding) {
            tvFavFoodName.text = fav.foodName
            tvFavMealInfo.text = "${fav.mealType} | ${fav.day}"
            ivFavFood.setImageResource(fav.imageResId)

            btnRemoveFav.setOnClickListener {
                onRemoveClick(fav)
            }

            // DRAG AND DROP IMPLEMENTATION
            // Long click or touch drag handle to initiate DragAndDrop
            cardFavourite.setOnLongClickListener { view ->
                val itemData = fav.foodId.toString()
                val item = ClipData.Item(itemData)
                val mimeTypes = arrayOf(ClipDescription.MIMETYPE_TEXT_PLAIN)
                val dragData = ClipData(fav.foodName, mimeTypes, item)

                val shadowBuilder = View.DragShadowBuilder(view)

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    view.startDragAndDrop(dragData, shadowBuilder, fav, 0)
                } else {
                    @Suppress("DEPRECATION")
                    view.startDrag(dragData, shadowBuilder, fav, 0)
                }
                true
            }
        }
    }

    override fun getItemCount(): Int = favourites.size

    fun updateList(newList: List<FavouriteFood>) {
        favourites = newList
        notifyDataSetChanged()
    }
}
