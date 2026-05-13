package com.darshan.arogyanidhi

import android.app.Application
import com.darshan.arogyanidhi.db.AppDatabase
import com.darshan.arogyanidhi.data.EligibilityRepository

class ArogyaNidhiApp : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { EligibilityRepository(database.eligibilityDao()) }
}
