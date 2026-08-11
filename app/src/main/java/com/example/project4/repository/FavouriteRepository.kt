package com.example.project4.repository

import androidx.lifecycle.LiveData
import com.example.project4.database.FavouriteFood
import com.example.project4.database.FavouriteFoodDao

/**
 * Repository pattern isolating Room Database operations from UI layer (Activities/Fragments).
 * Executes suspend database operations cleanly using Coroutines.
 */
class FavouriteRepository(private val dao: FavouriteFoodDao) {

    val allFavourites: LiveData<List<FavouriteFood>> = dao.getAllFavourites()
    val favouriteCount: LiveData<Int> = dao.getFavouriteCount()

    suspend fun insert(favourite: FavouriteFood) {
        dao.insertFavourite(favourite)
    }

    suspend fun delete(favourite: FavouriteFood) {
        dao.deleteFavourite(favourite)
    }

    suspend fun deleteById(foodId: Int) {
        dao.deleteById(foodId)
    }

    suspend fun isFavourite(foodId: Int): Boolean {
        return dao.isFavourite(foodId)
    }

    suspend fun getAllFavouritesList(): List<FavouriteFood> {
        return dao.getAllFavouritesList()
    }
}
