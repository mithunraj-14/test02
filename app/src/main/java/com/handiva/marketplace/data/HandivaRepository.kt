package com.handiva.marketplace.data

import com.handiva.marketplace.database.FavoriteCraftEntity
import com.handiva.marketplace.database.HandivaDao
import com.handiva.marketplace.database.RecentlyExploredEntity
import com.handiva.marketplace.model.ArtisanStory
import com.handiva.marketplace.model.Handicraft
import kotlinx.coroutines.flow.Flow

class HandivaRepository(private val dao: HandivaDao) {

    fun getAllCrafts(): List<Handicraft> = HandicraftCatalog.crafts

    fun getCraftById(id: String): Handicraft? = HandicraftCatalog.crafts.find { it.id == id }

    fun getAllArtisanStories(): List<ArtisanStory> = HandicraftCatalog.artisanStories

    fun observeFavoriteIds(): Flow<List<String>> = dao.observeFavoriteIds()

    fun observeRecentCraftIds(): Flow<List<String>> = dao.observeRecentCraftIds()

    suspend fun toggleFavorite(craftId: String) {
        if (dao.isFavorite(craftId)) {
            dao.removeFavorite(craftId)
        } else {
            dao.addFavorite(FavoriteCraftEntity(craftId = craftId))
        }
    }

    suspend fun removeFavorite(craftId: String) {
        dao.removeFavorite(craftId)
    }

    suspend fun addFavorite(craftId: String) {
        dao.addFavorite(FavoriteCraftEntity(craftId = craftId))
    }

    suspend fun markExplored(craftId: String) {
        dao.upsertRecentlyExplored(RecentlyExploredEntity(craftId = craftId))
    }
}
