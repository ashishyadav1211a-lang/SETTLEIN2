package com.example.settlein.data.model

data class UserPreferences(
    val city: String = "Kanpur",
    val preferredArea: String = "Kalyanpur",
    val accommodationTypes: List<String> = listOf("PG", "Hostel"),
    val minBudget: Int = 5000,
    val maxBudget: Int = 15000,
    val preferredLocation: String = "Near College",
    val roomPreference: String = "Single",
    val selectedAmenities: List<String> = listOf("Wi-Fi", "Food", "AC", "Furnished")
)
