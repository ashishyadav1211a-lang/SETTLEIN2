package com.example.settlein.ui.profile

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.settlein.data.model.UserProfile
import com.example.settlein.data.model.UserPreferences
import com.example.settlein.ui.theme.SettleInBluePrimary
import com.example.settlein.ui.theme.SettleInPurplePrimary
import com.example.settlein.ui.theme.SettleInTextPrimary
import com.example.settlein.ui.theme.SettleInTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    userProfile: UserProfile? = null,
    userPreferences: UserPreferences? = null,
    onNavigateBack: (() -> Unit)? = null,
    onNavigateToOnboarding: () -> Unit = {},
    onNavigateToAuth: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val context = LocalContext.current

    val name = userProfile?.displayName?.ifBlank { "Rahul Kumar" } ?: "Rahul Kumar"
    val email = userProfile?.email?.ifBlank { "rahul.kumar@example.com" } ?: "rahul.kumar@example.com"
    val role = userProfile?.role?.uppercase() ?: "STUDENT"
    val uid = userProfile?.uid ?: ""

    val city = userProfile?.city?.ifBlank { userPreferences?.city ?: "Kota" } ?: userPreferences?.city ?: "Kota"
    val area = userProfile?.preferredArea?.ifBlank { userPreferences?.preferredArea ?: "Talwandi" } ?: userPreferences?.preferredArea ?: "Talwandi"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Profile",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = SettleInTextPrimary,
                            fontSize = 20.sp
                        )
                    )
                },
                navigationIcon = {
                    if (onNavigateBack != null) {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = SettleInTextPrimary
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color(0xFFF8FAFC)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.BottomEnd
                        ) {
                            Surface(
                                modifier = Modifier.size(64.dp),
                                shape = CircleShape,
                                color = if (role == "OWNER") SettleInPurplePrimary else SettleInBluePrimary
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.fillMaxSize()
                                ) {
                                    Text(
                                        text = name.take(2).uppercase(),
                                        style = MaterialTheme.typography.headlineMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 22.sp
                                        )
                                    )
                                }
                            }

                            Surface(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clickable {
                                        Toast.makeText(context, "Edit Profile picture", Toast.LENGTH_SHORT).show()
                                    },
                                shape = CircleShape,
                                color = SettleInBluePrimary
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Outlined.Edit,
                                        contentDescription = "Edit",
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = SettleInTextPrimary,
                                        fontSize = 18.sp
                                    )
                                )
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Verified",
                                    tint = Color(0xFF10B981),
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(2.dp))

                            Text(
                                text = email,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = SettleInTextSecondary,
                                    fontSize = 13.sp
                                )
                            )

                            if (uid.isNotBlank()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "UID: ${uid.take(12)}...",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = SettleInTextSecondary,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = if (role == "OWNER") Color(0xFFF3E8FF) else Color(0xFFEBF3FE),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = if (role == "OWNER") Icons.Rounded.Home else Icons.Rounded.School,
                                    contentDescription = null,
                                    tint = if (role == "OWNER") SettleInPurplePrimary else SettleInBluePrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (role == "OWNER") "Property Owner" else "Student Member",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (role == "OWNER") SettleInPurplePrimary else SettleInBluePrimary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                )
                            }
                        }

                        Text(
                            text = "$city, $area",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = SettleInTextSecondary,
                                fontSize = 13.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "My Stay Preferences",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = SettleInTextPrimary,
                                fontSize = 16.sp
                            )
                        )

                        Text(
                            text = "Update",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = SettleInBluePrimary,
                                fontSize = 13.sp
                            ),
                            modifier = Modifier.clickable { onNavigateToOnboarding() }
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    PreferenceRow(
                        label = "City / Area",
                        value = "$city, $area"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PreferenceRow(
                        label = "Accommodation",
                        value = userPreferences?.accommodationTypes?.joinToString(", ") ?: "PG, Hostel"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    PreferenceRow(
                        label = "Monthly Budget",
                        value = "₹${userPreferences?.minBudget ?: 5000} – ₹${userPreferences?.maxBudget ?: 15000}"
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Account & Settings",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = SettleInTextPrimary,
                    fontSize = 17.sp
                ),
                modifier = Modifier.padding(start = 4.dp, bottom = 10.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SettingsItem(
                        icon = Icons.Outlined.Person,
                        title = "Account Security & Auth",
                        subtitle = if (uid.isNotBlank()) "Logged in as $email" else "Sign in or Create Account",
                        onClick = { onNavigateToAuth() }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    SettingsItem(
                        icon = Icons.Outlined.FavoriteBorder,
                        title = "Saved Properties",
                        subtitle = "View bookmarked rooms and hostels",
                        onClick = { Toast.makeText(context, "Saved Properties", Toast.LENGTH_SHORT).show() }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    SettingsItem(
                        icon = Icons.Outlined.Notifications,
                        title = "Notifications & Alerts",
                        subtitle = "Property match alerts",
                        onClick = { Toast.makeText(context, "Notifications", Toast.LENGTH_SHORT).show() }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    SettingsItem(
                        icon = Icons.Outlined.Security,
                        title = "Privacy & Security",
                        subtitle = "Password & permissions",
                        onClick = { Toast.makeText(context, "Privacy", Toast.LENGTH_SHORT).show() }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    SettingsItem(
                        icon = Icons.Outlined.Language,
                        title = "App Language",
                        subtitle = "English",
                        onClick = { Toast.makeText(context, "Language: English", Toast.LENGTH_SHORT).show() }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    SettingsItem(
                        icon = Icons.AutoMirrored.Outlined.HelpOutline,
                        title = "Help & Support",
                        subtitle = "FAQs & Customer Support",
                        onClick = { Toast.makeText(context, "Help Center", Toast.LENGTH_SHORT).show() }
                    )
                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    SettingsItem(
                        icon = Icons.AutoMirrored.Outlined.Logout,
                        title = "Log Out",
                        subtitle = "Sign out from this device",
                        titleColor = Color(0xFFEF4444),
                        onClick = {
                            onLogout()
                            Toast.makeText(context, "Logged out successfully", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PreferenceRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = SettleInTextSecondary,
                fontSize = 13.sp
            )
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.SemiBold,
                color = SettleInTextPrimary,
                fontSize = 13.sp
            )
        )
    }
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    titleColor: Color = SettleInTextPrimary,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(38.dp),
            shape = CircleShape,
            color = Color(0xFFF1F5F9)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (titleColor == Color(0xFFEF4444)) Color(0xFFEF4444) else SettleInBluePrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = titleColor,
                    fontSize = 15.sp
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = SettleInTextSecondary,
                    fontSize = 12.sp
                )
            )
        }

        Icon(
            imageVector = Icons.Outlined.ChevronRight,
            contentDescription = null,
            tint = SettleInTextSecondary,
            modifier = Modifier.size(20.dp)
        )
    }
}
