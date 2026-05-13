package com.darshan.arogyanidhi.data

import com.darshan.arogyanidhi.model.EligibilityResult
import com.darshan.arogyanidhi.model.QuestionAnswers

object EligibilityEngine {

    fun evaluate(answers: QuestionAnswers): EligibilityResult {
        val eligible = SchemeData.schemes.filter { scheme ->
            answers.incomeAnnual <= scheme.maxIncome &&
                (!scheme.requiresBpl || answers.hasBplCard) &&
                answers.familySize >= scheme.minFamilySize &&
                answers.age >= scheme.minAge &&
                (scheme.eligibleOccupations.contains("all") ||
                    scheme.eligibleOccupations.contains(answers.occupation.lowercase()))
        }

        val docs = linkedSetOf<String>()
        eligible.forEach { scheme ->
            scheme.documents.forEach { doc ->
                docs.add("${doc.name}${if (doc.isMandatory) " (Mandatory)" else ""}")
            }
        }

        val message = if (eligible.isEmpty()) {
            "No schemes matched your profile. Please visit your nearest office for manual verification."
        } else {
            "Great news! You qualify for ${eligible.size} scheme(s)."
        }

        return EligibilityResult(
            eligibleSchemes = eligible,
            message = message,
            checklist = docs.toList()
        )
    }
}
