package com.darshan.arogyanidhi.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "eligibility_records")
data class EligibilityRecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val incomeAnnual: Int,
    val hasBplCard: Boolean,
    val familySize: Int,
    val age: Int,
    val occupation: String,
    val district: String,
    val eligibleSchemeNames: String,
    val checklist: String,
    val message: String,
    val createdAt: Long = System.currentTimeMillis()
)
