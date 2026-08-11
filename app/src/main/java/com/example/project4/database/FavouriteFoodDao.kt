package com.example.project4.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/**
 * Data Access Object (DAO) providing database query methods for Favourite Foods.
 */
@Dao
interface FavouriteFoodDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavourite(favouriteFood: FavouriteFood)

    @Delete
    suspend fun deleteFavourite(favouriteFood: FavouriteFood)

    @Query("DELETE FROM favourite_foods WHERE foodId = :foodId")
    suspend fun deleteById(foodId: Int)

    @Query("SELECT * FROM favourite_foods ORDER BY addedTimestamp DESC")
    fun getAllFavourites(): LiveData<List<FavouriteFood>>

    @Query("SELECT * FROM favourite_foods")
    suspend fun getAllFavouritesList(): List<FavouriteFood>

    @Query("SELECT EXISTS(SELECT 1 FROM favourite_foods WHERE foodId = :foodId)")
    suspend fun isFavourite(foodId: Int): Boolean

    @Query("SELECT COUNT(*) FROM favourite_foods")
    fun getFavouriteCount(): LiveData<Int>
}
