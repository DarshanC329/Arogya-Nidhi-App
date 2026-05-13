package com.darshan.arogyanidhi.data

import androidx.lifecycle.LiveData
import com.darshan.arogyanidhi.db.EligibilityDao
import com.darshan.arogyanidhi.db.EligibilityRecordEntity

class EligibilityRepository(private val eligibilityDao: EligibilityDao) {

    val allRecords: LiveData<List<EligibilityRecordEntity>> = eligibilityDao.getAllRecords()

    suspend fun insert(record: EligibilityRecordEntity) {
        eligibilityDao.insert(record)
    }

    suspend fun latestRecord(): EligibilityRecordEntity? = eligibilityDao.getLatestRecord()
}
