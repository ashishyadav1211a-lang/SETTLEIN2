package com.example.settlein.ui.home

import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.CompareArrows
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.settlein.data.model.UserProfile
import com.example.settlein.data.model.UserPreferences
import com.example.settlein.ui.chat.ChatConversation
import com.example.settlein.ui.chat.ChatDetailScreen
import com.example.settlein.ui.chat.ChatListScreen
import com.example.settlein.ui.components.LocationSelectionDialog
import com.example.settlein.ui.profile.ProfileScreen
import com.example.settlein.ui.theme.SettleInTextPrimary
import com.example.settlein.ui.theme.SettleInTextSecondary

val SettleInGreenPrimary = Color(0xFF0D7A5F)
val SettleInGreenLightBg = Color(0xFFE6F4F1)
val SettleInGreenDarkBanner = Color(0xFF04533F)
val SettleInGreenTealBanner = Color(0xFF0F9473)

data class CategoryItemData(
    val title: String,
    val icon: ImageVector,
    val categoryId: String
)

data class PopularLocationData(
    val id: String,
    val name: String,
    val primaryColor: Color,
    val secondaryColor: Color
)

@Composable
fun HomeScreen(
    userProfile: UserProfile? = null,
    userPreferences: UserPreferences? = null,
    onNavigateToOnboarding: (String) -> Unit = {},
    onNavigateToMatches: () -> Unit = {},
    onPropertySelected: (String) -> Unit = {},
    onNavigateToRelocationServices: () -> Unit = {},
    onNavigateToAuth: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var activeChatConversation by remember { mutableStateOf<ChatConversation?>(null) }
    var selectedCity by remember { mutableStateOf(userPreferences?.city ?: "Kota") }
    var selectedArea by remember { mutableStateOf(userPreferences?.preferredArea ?: "Talwandi") }
    var showLocationDialog by remember { mutableStateOf(false) }

    if (showLocationDialog) {
        LocationSelectionDialog(
            currentCity = selectedCity,
            currentArea = selectedArea,
            onDismiss = { showLocationDialog = false },
            onLocationSelected = { newCity, newArea ->
                selectedCity = newCity
                selectedArea = newArea
            }
        )
    }

    val categoriesRow1 = remember {
        listOf(
            CategoryItemData("Rooms", Icons.Outlined.Storefront, "rooms"),
            CategoryItemData("PGs", Icons.Outlined.School, "pgs"),
            CategoryItemData("Hostels", Icons.Outlined.Apartment, "hostels"),
            CategoryItemData("Roommates", Icons.Rounded.Groups, "roommates")
        )
    }

    val categoriesRow2 = remember {
        listOf(
            CategoryItemData("Relocation\nServices", Icons.Outlined.LocalShipping, "relocation"),
            CategoryItemData("Compare", Icons.AutoMirrored.Outlined.CompareArrows, "compare"),
            CategoryItemData("Saved", Icons.Outlined.FavoriteBorder, "saved")
        )
    }

    val popularLocations = remember(selectedCity) {
        when (selectedCity.lowercase()) {
            "kanpur" -> listOf(
                PopularLocationData("1", "Kalyanpur", Color(0xFFB45309), Color(0xFFD97706)),
                PopularLocationData("2", "Rawatpur", Color(0xFF0369A1), Color(0xFF0284C7)),
                PopularLocationData("3", "Kakadeo", Color(0xFF7E22CE), Color(0xFFA855F7)),
                PopularLocationData("4", "Swaroop Nagar", Color(0xFF047857), Color(0xFF10B981))
            )
            "jaipur" -> listOf(
                PopularLocationData("1", "Malviya Nagar", Color(0xFFB45309), Color(0xFFD97706)),
                PopularLocationData("2", "Gopalpura", Color(0xFF0369A1), Color(0xFF0284C7)),
                PopularLocationData("3", "Raja Park", Color(0xFF7E22CE), Color(0xFFA855F7)),
                PopularLocationData("4", "Mansarovar", Color(0xFF047857), Color(0xFF10B981))
            )
            "delhi ncr", "delhi" -> listOf(
                PopularLocationData("1", "Mukherjee Nagar", Color(0xFFB45309), Color(0xFFD97706)),
                PopularLocationData("2", "GTB Nagar", Color(0xFF0369A1), Color(0xFF0284C7)),
                PopularLocationData("3", "Laxmi Nagar", Color(0xFF7E22CE), Color(0xFFA855F7)),
                PopularLocationData("4", "Hauz Khas", Color(0xFF047857), Color(0xFF10B981))
            )
            "lucknow" -> listOf(
                PopularLocationData("1", "Gomti Nagar", Color(0xFFB45309), Color(0xFFD97706)),
                PopularLocationData("2", "Hazratganj", Color(0xFF0369A1), Color(0xFF0284C7)),
                PopularLocationData("3", "Aliganj", Color(0xFF7E22CE), Color(0xFFA855F7)),
                PopularLocationData("4", "Indira Nagar", Color(0xFF047857), Color(0xFF10B981))
            )
            else -> listOf(
                PopularLocationData("1", "Talwandi", Color(0xFFB45309), Color(0xFFD97706)),
                PopularLocationData("2", "Vigyan Nagar", Color(0xFF0369A1), Color(0xFF0284C7)),
                PopularLocationData("3", "Lajpat Nagar", Color(0xFF7E22CE), Color(0xFFA855F7)),
                PopularLocationData("4", "Kota Uni...", Color(0xFF047857), Color(0xFF10B981))
            )
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier.border(width = 1.dp, color = Color(0xFFF1F5F9))
            ) {
                // Tab 0: Home
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = {
                        Icon(
                            imageVector = Icons.Rounded.Home,
                            contentDescription = "Home",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Home",
                            fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 11.sp
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SettleInGreenPrimary,
                        selectedTextColor = SettleInGreenPrimary,
                        indicatorColor = SettleInGreenLightBg,
                        unselectedIconColor = Color(0xFF64748B),
                        unselectedTextColor = Color(0xFF64748B)
                    )
                )

                // Tab 1: Search
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        onNavigateToMatches()
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = "Search",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Search",
                            fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 11.sp
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SettleInGreenPrimary,
                        selectedTextColor = SettleInGreenPrimary,
                        indicatorColor = SettleInGreenLightBg,
                        unselectedIconColor = Color(0xFF64748B),
                        unselectedTextColor = Color(0xFF64748B)
                    )
                )

                // Tab 2: Chat
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                        activeChatConversation = null
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.ChatBubbleOutline,
                            contentDescription = "Chat",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Chat",
                            fontWeight = if (selectedTab == 2) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 11.sp
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SettleInGreenPrimary,
                        selectedTextColor = SettleInGreenPrimary,
                        indicatorColor = SettleInGreenLightBg,
                        unselectedIconColor = Color(0xFF64748B),
                        unselectedTextColor = Color(0xFF64748B)
                    )
                )

                // Tab 3: Profile
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.PersonOutline,
                            contentDescription = "Profile",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Profile",
                            fontWeight = if (selectedTab == 3) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 11.sp
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SettleInGreenPrimary,
                        selectedTextColor = SettleInGreenPrimary,
                        indicatorColor = SettleInGreenLightBg,
                        unselectedIconColor = Color(0xFF64748B),
                        unselectedTextColor = Color(0xFF64748B)
                    )
                )
            }
        },
        containerColor = Color.White
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (selectedTab) {
                0 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        // Header Bar: Logo & Notification Bell
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    modifier = Modifier.size(32.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    color = SettleInGreenPrimary
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.fillMaxSize()
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Home,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = "SettleIn",
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = SettleInGreenPrimary,
                                        fontSize = 24.sp
                                    )
                                )
                            }

                            IconButton(
                                onClick = {
                                    Toast.makeText(context, "No new notifications", Toast.LENGTH_SHORT).show()
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Notifications,
                                    contentDescription = "Notifications",
                                    tint = SettleInTextPrimary,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Location Selector Row
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { showLocationDialog = true }
                                .padding(vertical = 4.dp, horizontal = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.LocationOn,
                                contentDescription = null,
                                tint = SettleInTextPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "$selectedCity ($selectedArea)",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = SettleInTextPrimary,
                                    fontSize = 17.sp
                                )
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Outlined.KeyboardArrowDown,
                                contentDescription = "Select City",
                                tint = SettleInTextPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Search Bar
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .clip(RoundedCornerShape(25.dp))
                                .border(width = 1.dp, color = Color(0xFFCBD5E1), shape = RoundedCornerShape(25.dp))
                                .clickable { onNavigateToOnboarding("PG") },
                            color = Color.White
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Search,
                                    contentDescription = "Search",
                                    tint = Color(0xFF64748B),
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Search by area, college, or locality...",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = Color(0xFF94A3B8),
                                        fontSize = 14.sp
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Hero Banner Card
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { onNavigateToOnboarding("PG") },
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = SettleInGreenDarkBanner),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        brush = Brush.horizontalGradient(
                                            colors = listOf(
                                                SettleInGreenDarkBanner,
                                                SettleInGreenTealBanner
                                            )
                                        )
                                    )
                            ) {
                                Canvas(
                                    modifier = Modifier.fillMaxSize()
                                ) {
                                    val w = size.width
                                    val h = size.height

                                    val palaceColor = Color.White.copy(alpha = 0.18f)

                                    drawArc(
                                        color = palaceColor,
                                        startAngle = 180f,
                                        sweepAngle = 180f,
                                        useCenter = true,
                                        topLeft = Offset(w * 0.62f, h * 0.25f),
                                        size = Size(w * 0.18f, h * 0.35f)
                                    )

                                    drawArc(
                                        color = palaceColor,
                                        startAngle = 180f,
                                        sweepAngle = 180f,
                                        useCenter = true,
                                        topLeft = Offset(w * 0.76f, h * 0.15f),
                                        size = Size(w * 0.22f, h * 0.45f)
                                    )

                                    drawRect(
                                        color = palaceColor,
                                        topLeft = Offset(w * 0.65f, h * 0.40f),
                                        size = Size(w * 0.32f, h * 0.60f)
                                    )

                                    for (i in 0..3) {
                                        val xPos = w * (0.67f + i * 0.07f)
                                        drawArc(
                                            color = Color.White.copy(alpha = 0.25f),
                                            startAngle = 180f,
                                            sweepAngle = 180f,
                                            useCenter = true,
                                            topLeft = Offset(xPos, h * 0.55f),
                                            size = Size(w * 0.05f, h * 0.15f)
                                        )
                                    }
                                }

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(20.dp),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(
                                            text = "Find Your Perfect\nStay in $selectedCity",
                                            style = MaterialTheme.typography.titleLarge.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White,
                                                fontSize = 20.sp,
                                                lineHeight = 25.sp
                                            )
                                        )

                                        Spacer(modifier = Modifier.height(10.dp))

                                        Text(
                                            text = "Verified properties  •  Direct owners\n•  No brokerage",
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                color = Color.White.copy(alpha = 0.9f),
                                                fontSize = 12.sp,
                                                lineHeight = 16.sp,
                                                fontWeight = FontWeight.Normal
                                            )
                                        )
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .padding(16.dp)
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF044D38))
                                        .clickable { onNavigateToOnboarding("PG") },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = "Find Stay",
                                        tint = Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Quick Action Grid - Row 1 (Rooms, PGs, Hostels, Roommates)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            categoriesRow1.forEach { item ->
                                CategoryIconButton(
                                    data = item,
                                    onClick = {
                                        when (item.categoryId) {
                                            "rooms" -> onNavigateToOnboarding("Room")
                                            "pgs" -> onNavigateToOnboarding("PG")
                                            "hostels" -> onNavigateToOnboarding("Hostel")
                                            "roommates" -> Toast.makeText(context, "Roommates finder opening...", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Quick Action Grid - Row 2 (Relocation Services, Compare, Saved)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Start
                        ) {
                            categoriesRow2.forEachIndexed { index, item ->
                                CategoryIconButton(
                                    data = item,
                                    onClick = {
                                        when (item.categoryId) {
                                            "relocation" -> onNavigateToRelocationServices()
                                            "compare" -> Toast.makeText(context, "Compare Properties", Toast.LENGTH_SHORT).show()
                                            "saved" -> Toast.makeText(context, "Saved Properties", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                )
                                if (index < categoriesRow2.size - 1) {
                                    Spacer(modifier = Modifier.width(28.dp))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(28.dp))

                        // Popular Locations Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Popular Locations",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = SettleInTextPrimary,
                                    fontSize = 18.sp
                                )
                            )

                            Text(
                                text = "View all",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = SettleInGreenPrimary,
                                    fontSize = 13.sp
                                ),
                                modifier = Modifier.clickable {
                                    Toast.makeText(context, "Viewing all locations in $selectedCity", Toast.LENGTH_SHORT).show()
                                }
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Popular Locations Horizontal List
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            contentPadding = PaddingValues(end = 16.dp)
                        ) {
                            items(popularLocations) { location ->
                                LocationCardItem(
                                    location = location,
                                    onClick = {
                                        onNavigateToOnboarding("PG")
                                    }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
                1 -> {
                    onNavigateToMatches()
                }
                2 -> {
                    if (activeChatConversation != null) {
                        ChatDetailScreen(
                            chat = activeChatConversation!!,
                            onNavigateBack = { activeChatConversation = null }
                        )
                    } else {
                        ChatListScreen(
                            onSelectChat = { chat ->
                                activeChatConversation = chat
                            }
                        )
                    }
                }
                3 -> {
                    ProfileScreen(
                        userProfile = userProfile,
                        userPreferences = userPreferences?.copy(city = selectedCity, preferredArea = selectedArea)
                            ?: UserPreferences(city = selectedCity, preferredArea = selectedArea),
                        onNavigateToOnboarding = { onNavigateToOnboarding("PG") },
                        onNavigateToAuth = onNavigateToAuth,
                        onLogout = onLogout
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryIconButton(
    data: CategoryItemData,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(76.dp)
            .clickable { onClick() }
    ) {
        Surface(
            modifier = Modifier.size(56.dp),
            shape = CircleShape,
            color = SettleInGreenLightBg
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    imageVector = data.icon,
                    contentDescription = data.title,
                    tint = SettleInGreenPrimary,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = data.title,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = SettleInTextPrimary,
                textAlign = TextAlign.Center,
                lineHeight = 15.sp
            )
        )
    }
}

@Composable
private fun LocationCardItem(
    location: PopularLocationData,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(115.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                location.secondaryColor,
                                location.primaryColor
                            )
                        )
                    )
            ) {
                Canvas(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val w = size.width
                    val h = size.height

                    val archColor = Color.White.copy(alpha = 0.3f)

                    drawArc(
                        color = archColor,
                        startAngle = 180f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(w * 0.35f, h * 0.35f),
                        size = Size(w * 0.3f, h * 0.5f)
                    )

                    drawRoundRect(
                        color = archColor,
                        topLeft = Offset(w * 0.15f, h * 0.25f),
                        size = Size(w * 0.12f, h * 0.75f),
                        cornerRadius = CornerRadius(4f, 4f)
                    )

                    drawRoundRect(
                        color = archColor,
                        topLeft = Offset(w * 0.73f, h * 0.25f),
                        size = Size(w * 0.12f, h * 0.75f),
                        cornerRadius = CornerRadius(4f, 4f)
                    )

                    drawLine(
                        color = Color.White.copy(alpha = 0.25f),
                        start = Offset(w * 0.1f, h * 0.88f),
                        end = Offset(w * 0.9f, h * 0.88f),
                        strokeWidth = 3f
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = location.name,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = SettleInTextPrimary
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            )
        }
    }
}
