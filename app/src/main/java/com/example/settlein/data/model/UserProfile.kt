package com.example.settlein.data.model

data class UserProfile(
    val uid: String = "",
    val displayName: String = "",
    val email: String = "",
    val role: String = "STUDENT", // "STUDENT" or "OWNER"
    val city: String = "Kota",
    val preferredArea: String = "Talwandi",
    val accommodationTypes: List<String> = listOf("PG", "Hostel"),
    val minBudget: Int = 5000,
    val maxBudget: Int = 15000,
    val preferredLocation: String = "Near College",
    val roomPreference: String = "Single",
    val selectedAmenities: List<String> = listOf("Wi-Fi", "Food", "AC", "Furnished"),
    val createdAt: Long = System.currentTimeMillis()
)
