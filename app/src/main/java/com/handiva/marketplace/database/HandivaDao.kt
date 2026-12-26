package com.handiva.marketplace.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HandivaDao {

    @Query("SELECT craftId FROM favorite_crafts ORDER BY addedAtMillis DESC")
    fun observeFavoriteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(item: FavoriteCraftEntity)

    @Query("DELETE FROM favorite_crafts WHERE craftId = :craftId")
    suspend fun removeFavorite(craftId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_crafts WHERE craftId = :craftId)")
    suspend fun isFavorite(craftId: String): Boolean

    @Query("SELECT craftId FROM recently_explored ORDER BY viewedAtMillis DESC LIMIT 10")
    fun observeRecentCraftIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRecentlyExplored(item: RecentlyExploredEntity)
}
