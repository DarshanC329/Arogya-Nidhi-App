package com.darshan.arogyanidhi.model

data class EligibilityResult(
    val eligibleSchemes: List<Scheme>,
    val message: String,
    val checklist: List<String>
)
