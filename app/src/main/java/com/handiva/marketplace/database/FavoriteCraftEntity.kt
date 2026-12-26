package com.handiva.marketplace.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_crafts")
data class FavoriteCraftEntity(
    @PrimaryKey val craftId: String,
    val addedAtMillis: Long = System.currentTimeMillis(),
)
