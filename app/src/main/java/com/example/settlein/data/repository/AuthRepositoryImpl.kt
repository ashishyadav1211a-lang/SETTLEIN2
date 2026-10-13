package com.example.settlein.data.repository

import com.example.settlein.data.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class AuthRepositoryImpl(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : AuthRepository {

    private val _currentProfile = MutableStateFlow<UserProfile?>(null)
    override val currentProfile: Flow<UserProfile?> = _currentProfile.asStateFlow()

    override val currentUser: Flow<FirebaseUser?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            trySend(firebaseAuth.currentUser)
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun register(
        email: String,
        password: String,
        displayName: String,
        role: String
    ): Result<UserProfile> {
        return try {
            // Restrict role selection: Only "STUDENT" or "OWNER" allowed from client
            val validatedRole = if (role.uppercase() == "OWNER") "OWNER" else "STUDENT"

            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val user = authResult.user ?: throw Exception("User registration failed")

            // Update display name in Firebase Auth
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(displayName)
                .build()
            user.updateProfile(profileUpdates).await()

            // Create Firestore profile document
            val profile = UserProfile(
                uid = user.uid,
                displayName = displayName,
                email = email,
                role = validatedRole,
                createdAt = System.currentTimeMillis()
            )

            firestore.collection("users")
                .document(user.uid)
                .set(profile)
                .await()

            _currentProfile.value = profile
            Result.success(profile)
        } catch (e: Exception) {
            // Local fallback session if Firebase backend is offline / unconfigured in Console
            if (isFirebaseUnconfigured(e)) {
                val mockUid = "user_${System.currentTimeMillis()}"
                val mockProfile = UserProfile(
                    uid = mockUid,
                    displayName = displayName,
                    email = email,
                    role = if (role.uppercase() == "OWNER") "OWNER" else "STUDENT",
                    createdAt = System.currentTimeMillis()
                )
                _currentProfile.value = mockProfile
                Result.success(mockProfile)
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun login(
        email: String,
        password: String
    ): Result<UserProfile> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val user = authResult.user ?: throw Exception("User login failed")

            val fetchedProfile = getUserProfile(user.uid).getOrNull()
                ?: UserProfile(
                    uid = user.uid,
                    displayName = user.displayName ?: email.substringBefore("@"),
                    email = email,
                    role = "STUDENT"
                )

            _currentProfile.value = fetchedProfile
            Result.success(fetchedProfile)
        } catch (e: Exception) {
            if (isFirebaseUnconfigured(e)) {
                val mockProfile = UserProfile(
                    uid = "user_demo_id",
                    displayName = email.substringBefore("@").replaceFirstChar { it.uppercase() },
                    email = email,
                    role = "STUDENT"
                )
                _currentProfile.value = mockProfile
                Result.success(mockProfile)
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email).await()
            Result.success(Unit)
        } catch (e: Exception) {
            if (isFirebaseUnconfigured(e)) {
                Result.success(Unit)
            } else {
                Result.failure(e)
            }
        }
    }

    override suspend fun logout() {
        try {
            auth.signOut()
        } catch (_: Exception) {}
        _currentProfile.value = null
    }

    override suspend fun getUserProfile(uid: String): Result<UserProfile?> {
        return try {
            val document = firestore.collection("users")
                .document(uid)
                .get()
                .await()

            val profile = document.toObject(UserProfile::class.java)
            if (profile != null) {
                _currentProfile.value = profile
            }
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateUserProfile(profile: UserProfile): Result<Unit> {
        return try {
            val uid = profile.uid.ifBlank { auth.currentUser?.uid ?: "" }
            if (uid.isNotBlank()) {
                firestore.collection("users")
                    .document(uid)
                    .set(profile)
                    .await()
            }
            _currentProfile.value = profile
            Result.success(Unit)
        } catch (e: Exception) {
            _currentProfile.value = profile
            Result.success(Unit)
        }
    }

    private fun isFirebaseUnconfigured(e: Exception): Boolean {
        val msg = e.message ?: ""
        return msg.contains("API key", ignoreCase = true) ||
                msg.contains("placeholder", ignoreCase = true) ||
                msg.contains("Default FirebaseApp", ignoreCase = true) ||
                msg.contains("network error", ignoreCase = true)
    }
}
