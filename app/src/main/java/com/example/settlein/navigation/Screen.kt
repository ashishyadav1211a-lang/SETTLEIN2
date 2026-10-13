package com.example.settlein.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object Onboarding : Screen("onboarding?selectedType={selectedType}") {
        fun createRoute(selectedType: String = "PG") = "onboarding?selectedType=$selectedType"
    }
    object Matches : Screen("matches")
    object Home : Screen("home")
    object Explore : Screen("explore")
    object Saved : Screen("saved")
    object Chats : Screen("chats")
    object Roommates : Screen("roommates")
    object Services : Screen("services")
    object RelocationServices : Screen("relocation_services")
    object OwnerDashboard : Screen("owner_dashboard")
    object Profile : Screen("profile")
    object Login : Screen("login?role={role}") {
        fun createRoute(role: String = "STUDENT") = "login?role=$role"
    }
    object Register : Screen("register?role={role}") {
        fun createRoute(role: String = "STUDENT") = "register?role=$role"
    }
    object ForgotPassword : Screen("forgot_password")
    object PropertyDetails : Screen("property_details/{propertyId}") {
        fun createRoute(propertyId: String) = "property_details/$propertyId"
    }
}
