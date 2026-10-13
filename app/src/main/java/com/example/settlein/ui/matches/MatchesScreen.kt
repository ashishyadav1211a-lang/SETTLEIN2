package com.example.settlein.ui.matches

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.settlein.data.model.UserPreferences
import com.example.settlein.ui.theme.SettleInBlueDark
import com.example.settlein.ui.theme.SettleInBlueLight
import com.example.settlein.ui.theme.SettleInBluePrimary
import com.example.settlein.ui.theme.SettleInGreenBg
import com.example.settlein.ui.theme.SettleInGreenVerified
import com.example.settlein.ui.theme.SettleInTextPrimary
import com.example.settlein.ui.theme.SettleInTextSecondary

data class PropertyMatch(
    val id: String,
    val name: String,
    val area: String,
    val city: String,
    val matchPercentage: Int,
    val rating: Double,
    val reviewCount: Int,
    val monthlyRent: Int,
    val amenities: List<String>,
    val isVerified: Boolean = true
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchesScreen(
    userPreferences: UserPreferences?,
    onNavigateBack: () -> Unit,
    onPropertySelected: (String) -> Unit
) {
    val currentCity = userPreferences?.city ?: "Kota"
    val currentArea = userPreferences?.preferredArea ?: "Talwandi"

    val sampleProperties = remember(currentCity, currentArea) {
        when (currentCity.lowercase()) {
            "kota" -> listOf(
                PropertyMatch("prop_1", "Allen View PG & Hostel", currentArea, "Kota", 96, 4.8, 142, 8500, listOf("Wi-Fi", "Food", "AC", "Furnished")),
                PropertyMatch("prop_2", "Resonance Scholars Hostel", "Vigyan Nagar", "Kota", 91, 4.6, 110, 7800, listOf("Wi-Fi", "Food", "AC", "Study Room")),
                PropertyMatch("prop_3", "Landmark Student Residency", "Landmark City", "Kota", 87, 4.4, 88, 9200, listOf("Wi-Fi", "AC", "Washing Machine")),
                PropertyMatch("prop_4", "Dadabari Rooms & PG", "Dadabari", "Kota", 82, 4.3, 54, 6500, listOf("Wi-Fi", "Furnished"))
            )
            "jaipur" -> listOf(
                PropertyMatch("prop_1", "Pink City Student PG", currentArea, "Jaipur", 95, 4.7, 115, 8200, listOf("Wi-Fi", "Food", "AC", "Furnished")),
                PropertyMatch("prop_2", "Gopalpura Coaching Hostel", "Gopalpura", "Jaipur", 90, 4.5, 92, 7500, listOf("Wi-Fi", "Food", "AC")),
                PropertyMatch("prop_3", "Royal Residency Rooms", "Mansarovar", "Jaipur", 85, 4.3, 64, 9000, listOf("Wi-Fi", "Parking", "Furnished"))
            )
            "delhi ncr", "delhi" -> listOf(
                PropertyMatch("prop_1", "Campus View PG & Rooms", currentArea, "Delhi NCR", 94, 4.8, 160, 11000, listOf("Wi-Fi", "Food", "AC", "Security")),
                PropertyMatch("prop_2", "GTB Nagar Student Hostel", "GTB Nagar", "Delhi NCR", 89, 4.6, 125, 12500, listOf("Wi-Fi", "AC", "Laundry")),
                PropertyMatch("prop_3", "Laxmi Nagar Girls & Boys PG", "Laxmi Nagar", "Delhi NCR", 83, 4.3, 78, 9500, listOf("Wi-Fi", "Furnished"))
            )
            "lucknow" -> listOf(
                PropertyMatch("prop_1", "Awadh Student PG & Hostel", currentArea, "Lucknow", 93, 4.6, 98, 8000, listOf("Wi-Fi", "Food", "AC")),
                PropertyMatch("prop_2", "Aliganj Residency Rooms", "Aliganj", "Lucknow", 88, 4.4, 76, 7200, listOf("Wi-Fi", "Furnished", "AC"))
            )
            else -> listOf(
                PropertyMatch("prop_1", "Sunrise PG & Hostel", currentArea, currentCity, 94, 4.7, 128, 8500, listOf("Wi-Fi", "Food", "AC", "Furnished")),
                PropertyMatch("prop_2", "Greenwood Student Living", currentArea, currentCity, 89, 4.5, 94, 7200, listOf("Wi-Fi", "Washing Machine", "Food", "Parking")),
                PropertyMatch("prop_3", "Metro View Flat & Rooms", "Central Area", currentCity, 82, 4.3, 62, 10500, listOf("Furnished", "AC", "Wi-Fi"))
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Rooms & PGs in $currentCity",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = SettleInTextPrimary
                            )
                        )
                        Text(
                            text = "Based on your budget & preferences",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SettleInTextSecondary
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = SettleInTextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF8FAFC))
            )
        },
        containerColor = Color(0xFFF8FAFC)
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(sampleProperties) { property ->
                PropertyCardItem(
                    property = property,
                    onViewDetails = { onPropertySelected(property.id) }
                )
            }
        }
    }
}

@Composable
private fun PropertyCardItem(
    property: PropertyMatch,
    onViewDetails: () -> Unit
) {
    var isSaved by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable { onViewDetails() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .background(Color(0xFFE2E8F0))
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Home,
                        contentDescription = null,
                        tint = Color(0xFF94A3B8),
                        modifier = Modifier.size(64.dp)
                    )
                }

                Surface(
                    color = SettleInBluePrimary,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .padding(12.dp)
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        text = "${property.matchPercentage}% Match",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                IconButton(
                    onClick = { isSaved = !isSaved },
                    modifier = Modifier
                        .padding(8.dp)
                        .align(Alignment.TopEnd)
                        .size(36.dp)
                        .background(Color.White.copy(alpha = 0.85f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = "Save",
                        tint = if (isSaved) Color(0xFFEF4444) else SettleInTextSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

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
                        text = property.name,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = SettleInTextPrimary
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    if (property.isVerified) {
                        Surface(
                            color = SettleInGreenBg,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Verified,
                                    contentDescription = null,
                                    tint = SettleInGreenVerified,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Verified",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = SettleInGreenVerified,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = SettleInTextSecondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = "${property.area}, ${property.city}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = SettleInTextSecondary,
                            fontSize = 13.sp
                        )
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = Color(0xFFF59E0B),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = "${property.rating} (${property.reviewCount})",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = SettleInTextPrimary,
                            fontSize = 13.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = property.amenities.joinToString(" • "),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = SettleInBlueDark,
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "₹${property.monthlyRent}",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = SettleInBluePrimary,
                                fontSize = 20.sp
                            )
                        )
                        Text(
                            text = "/month",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = SettleInTextSecondary
                            )
                        )
                    }

                    Button(
                        onClick = onViewDetails,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SettleInBlueLight)
                    ) {
                        Text(
                            text = "View Details",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = SettleInBlueDark
                            )
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = SettleInBlueDark,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
