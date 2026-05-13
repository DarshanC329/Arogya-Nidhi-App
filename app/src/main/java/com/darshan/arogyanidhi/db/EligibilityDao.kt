package com.darshan.arogyanidhi.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface EligibilityDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: EligibilityRecordEntity)

    @Query("SELECT * FROM eligibility_records ORDER BY createdAt DESC")
    fun getAllRecords(): LiveData<List<EligibilityRecordEntity>>

    @Query("SELECT * FROM eligibility_records ORDER BY createdAt DESC LIMIT 1")
    suspend fun getLatestRecord(): EligibilityRecordEntity?
}
