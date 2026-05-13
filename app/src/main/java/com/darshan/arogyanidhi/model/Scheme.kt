package com.darshan.arogyanidhi.model

data class Scheme(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val maxIncome: Int,
    val requiresBpl: Boolean,
    val minFamilySize: Int,
    val minAge: Int,
    val eligibleOccupations: List<String>,
    val coverageAmount: String,
    val issuingAuthority: String,
    val documents: List<DocumentItem>
)
