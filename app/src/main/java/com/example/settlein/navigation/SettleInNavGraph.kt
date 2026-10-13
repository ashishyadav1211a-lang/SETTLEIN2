package com.example.settlein.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.settlein.data.model.UserPreferences
import com.example.settlein.ui.auth.AuthViewModel
import com.example.settlein.ui.auth.ForgotPasswordScreen
import com.example.settlein.ui.auth.LoginScreen
import com.example.settlein.ui.auth.RegisterScreen
import com.example.settlein.ui.home.HomeScreen
import com.example.settlein.ui.matches.MatchesScreen
import com.example.settlein.ui.onboarding.OnboardingScreen
import com.example.settlein.ui.owner.OwnerDashboardScreen
import com.example.settlein.ui.profile.ProfileScreen
import com.example.settlein.ui.property.PropertyDetailsScreen
import com.example.settlein.ui.relocation.RelocationServicesScreen
import com.example.settlein.ui.splash.SplashScreen
import com.example.settlein.ui.welcome.WelcomeScreen

@Composable
fun SettleInNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Splash.route,
    authViewModel: AuthViewModel = viewModel()
) {
    val context = LocalContext.current
    var savedPreferences by remember { mutableStateOf<UserPreferences?>(null) }
    val currentProfile by authViewModel.currentProfile.collectAsState(initial = null)

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onSelectStudent = {
                    navController.navigate(Screen.Home.route)
                },
                onSelectOwner = {
                    navController.navigate(Screen.OwnerDashboard.route)
                }
            )
        }

        composable(
            route = Screen.Login.route,
            arguments = listOf(navArgument("role") { defaultValue = "STUDENT" })
        ) { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role") ?: "STUDENT"
            LoginScreen(
                viewModel = authViewModel,
                initialRole = role,
                onNavigateBack = { navController.popBackStack() },
                onLoginSuccess = { profile ->
                    if (profile.role == "OWNER") {
                        navController.navigate(Screen.OwnerDashboard.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    }
                },
                onNavigateToRegister = { targetRole ->
                    navController.navigate(Screen.Register.createRoute(targetRole))
                },
                onNavigateToForgotPassword = {
                    navController.navigate(Screen.ForgotPassword.route)
                }
            )
        }

        composable(
            route = Screen.Register.route,
            arguments = listOf(navArgument("role") { defaultValue = "STUDENT" })
        ) { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role") ?: "STUDENT"
            RegisterScreen(
                viewModel = authViewModel,
                initialRole = role,
                onNavigateBack = { navController.popBackStack() },
                onRegisterSuccess = { profile ->
                    if (profile.role == "OWNER") {
                        navController.navigate(Screen.OwnerDashboard.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Screen.Onboarding.createRoute("PG")) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.createRoute(role))
                }
            )
        }

        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                viewModel = authViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                userProfile = currentProfile,
                userPreferences = savedPreferences,
                onNavigateToOnboarding = { selectedType ->
                    navController.navigate(Screen.Onboarding.createRoute(selectedType))
                },
                onNavigateToMatches = {
                    navController.navigate(Screen.Matches.route)
                },
                onPropertySelected = { propertyId ->
                    navController.navigate(Screen.PropertyDetails.createRoute(propertyId))
                },
                onNavigateToRelocationServices = {
                    navController.navigate(Screen.RelocationServices.route)
                },
                onNavigateToAuth = {
                    navController.navigate(Screen.Login.createRoute("STUDENT"))
                },
                onLogout = {
                    authViewModel.logout()
                }
            )
        }

        composable(Screen.RelocationServices.route) {
            RelocationServicesScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.OwnerDashboard.route) {
            OwnerDashboardScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.Onboarding.route,
            arguments = listOf(navArgument("selectedType") { defaultValue = "PG" })
        ) { backStackEntry ->
            val selectedType = backStackEntry.arguments?.getString("selectedType") ?: "PG"
            OnboardingScreen(
                initialAccommodation = selectedType,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onContinue = { preferences ->
                    savedPreferences = preferences
                    currentProfile?.let { profile ->
                        authViewModel.updateUserPreferences(
                            profile.copy(
                                city = preferences.city,
                                preferredArea = preferences.preferredArea,
                                accommodationTypes = preferences.accommodationTypes,
                                minBudget = preferences.minBudget,
                                maxBudget = preferences.maxBudget
                            )
                        )
                    }
                    navController.navigate(Screen.Matches.route)
                }
            )
        }

        composable(Screen.Matches.route) {
            MatchesScreen(
                userPreferences = savedPreferences,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onPropertySelected = { propertyId ->
                    navController.navigate(Screen.PropertyDetails.createRoute(propertyId))
                }
            )
        }

        composable(Screen.PropertyDetails.route) { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getString("propertyId") ?: "prop_1"
            PropertyDetailsScreen(
                propertyId = propertyId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
