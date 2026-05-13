package com.darshan.arogyanidhi.data

import com.darshan.arogyanidhi.model.DocumentItem
import com.darshan.arogyanidhi.model.Scheme

object SchemeData {
    val schemes = listOf(
        Scheme(
            id = 1,
            name = "Ayushman Bharat - PM-JAY",
            category = "Health Insurance",
            description = "Provides free treatment up to Rs 5 lakh per year per family.",
            maxIncome = 200000,
            requiresBpl = false,
            minFamilySize = 1,
            minAge = 18,
            eligibleOccupations = listOf("all"),
            coverageAmount = "Rs 5,00,000 per year",
            issuingAuthority = "National Health Authority",
            documents = listOf(
                DocumentItem(101, "Aadhaar card", true),
                DocumentItem(102, "Ration card", true),
                DocumentItem(103, "Income certificate", true)
            )
        ),
        Scheme(
            id = 2,
            name = "Arogya Karnataka (SAST)",
            category = "State Health Scheme",
            description = "Cashless treatment for Karnataka residents.",
            maxIncome = 500000,
            requiresBpl = false,
            minFamilySize = 1,
            minAge = 18,
            eligibleOccupations = listOf("all"),
            coverageAmount = "Rs 1,50,000 - Rs 5,00,000 per year",
            issuingAuthority = "Karnataka Health Department",
            documents = listOf(
                DocumentItem(201, "Aadhaar card", true),
                DocumentItem(202, "Karnataka domicile proof", true),
                DocumentItem(203, "Mobile number for OTP", true)
            )
        ),
        Scheme(
            id = 3,
            name = "Janani Suraksha Yojana (JSY)",
            category = "Maternal Health",
            description = "Cash assistance for institutional delivery.",
            maxIncome = 150000,
            requiresBpl = true,
            minFamilySize = 2,
            minAge = 18,
            eligibleOccupations = listOf("all"),
            coverageAmount = "Rs 1,400 rural / Rs 1,000 urban",
            issuingAuthority = "Ministry of Health",
            documents = listOf(
                DocumentItem(301, "Aadhaar card", true),
                DocumentItem(302, "BPL ration card", true),
                DocumentItem(303, "Bank account passbook", true)
            )
        ),
        Scheme(
            id = 4,
            name = "Pradhan Mantri Suraksha Bima Yojana",
            category = "Accident Insurance",
            description = "Accidental death and disability insurance.",
            maxIncome = 1000000,
            requiresBpl = false,
            minFamilySize = 1,
            minAge = 18,
            eligibleOccupations = listOf("all"),
            coverageAmount = "Rs 2,00,000",
            issuingAuthority = "Ministry of Finance",
            documents = listOf(
                DocumentItem(401, "Aadhaar card", true),
                DocumentItem(402, "Bank account details", true)
            )
        ),
        Scheme(
            id = 5,
            name = "Aam Aadmi Bima Yojana (AABY)",
            category = "Life & Disability Insurance",
            description = "Coverage for rural landless households.",
            maxIncome = 100000,
            requiresBpl = false,
            minFamilySize = 2,
            minAge = 18,
            eligibleOccupations = listOf(
                "farmer",
                "agricultural laborer",
                "fisherman",
                "weaver",
                "daily wage worker"
            ),
            coverageAmount = "Rs 30,000 / Rs 75,000",
            issuingAuthority = "LIC of India",
            documents = listOf(
                DocumentItem(501, "Aadhaar card", true),
                DocumentItem(502, "Occupation certificate", true),
                DocumentItem(503, "Age proof", true)
            )
        )
    )
}
