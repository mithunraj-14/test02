package com.handiva.marketplace

import android.app.Application
import com.handiva.marketplace.data.HandivaRepository
import com.handiva.marketplace.database.HandivaDatabase

class HandivaApplication : Application() {
    val database: HandivaDatabase by lazy { HandivaDatabase.getInstance(this) }
    val repository: HandivaRepository by lazy { HandivaRepository(database.handivaDao()) }
}
