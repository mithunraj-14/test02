package com.handiva.marketplace.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recently_explored")
data class RecentlyExploredEntity(
    @PrimaryKey val craftId: String,
    val viewedAtMillis: Long = System.currentTimeMillis(),
)
