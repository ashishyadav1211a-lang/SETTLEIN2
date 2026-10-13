package com.example.settlein.data.repository

import com.example.settlein.data.model.UserProfile
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<FirebaseUser?>
    val currentProfile: Flow<UserProfile?>
    
    suspend fun register(
        email: String,
        password: String,
        displayName: String,
        role: String
    ): Result<UserProfile>

    suspend fun login(
        email: String,
        password: String
    ): Result<UserProfile>

    suspend fun resetPassword(email: String): Result<Unit>

    suspend fun logout()

    suspend fun getUserProfile(uid: String): Result<UserProfile?>

    suspend fun updateUserProfile(profile: UserProfile): Result<Unit>
}
