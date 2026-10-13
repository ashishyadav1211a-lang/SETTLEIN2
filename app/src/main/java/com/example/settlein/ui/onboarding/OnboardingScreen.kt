package com.example.settlein.ui.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.settlein.data.model.UserPreferences
import com.example.settlein.ui.theme.SettleInBlueDark
import com.example.settlein.ui.theme.SettleInBlueLight
import com.example.settlein.ui.theme.SettleInBluePrimary
import com.example.settlein.ui.theme.SettleInTextPrimary
import com.example.settlein.ui.theme.SettleInTextSecondary

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    initialAccommodation: String = "PG",
    onNavigateBack: () -> Unit,
    onContinue: (UserPreferences) -> Unit
) {
    var city by remember { mutableStateOf("Kota") }
    var preferredArea by remember { mutableStateOf("Talwandi") }

    val accommodationOptions = listOf("PG", "Hostel", "Flat", "Room", "Shared Room")
    var selectedAccommodations by remember { mutableStateOf(setOf(initialAccommodation)) }

    var budgetRange by remember { mutableStateOf(5000f..15000f) }

    val locationOptions = listOf("Near College", "Near Office", "Near Metro", "Any Location")
    var selectedLocation by remember { mutableStateOf("Near College") }

    val roomOptions = listOf("Single", "Double Sharing", "Triple Sharing")
    var selectedRoom by remember { mutableStateOf("Single") }

    val amenityOptions = listOf("Wi-Fi", "AC", "Food", "Washing Machine", "Parking", "Furnished")
    var selectedAmenities by remember { mutableStateOf(setOf("Wi-Fi", "Food", "AC", "Furnished")) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tell Us What You Need",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = SettleInTextPrimary
                        )
                    )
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
        bottomBar = {
            Surface(
                shadowElevation = 8.dp,
                color = Color.White
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Button(
                        onClick = {
                            val prefs = UserPreferences(
                                city = city,
                                preferredArea = preferredArea,
                                accommodationTypes = selectedAccommodations.toList(),
                                minBudget = budgetRange.start.toInt(),
                                maxBudget = budgetRange.endInclusive.toInt(),
                                preferredLocation = selectedLocation,
                                roomPreference = selectedRoom,
                                selectedAmenities = selectedAmenities.toList()
                            )
                            onContinue(prefs)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SettleInBluePrimary)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Continue",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        },
        containerColor = Color(0xFFF8FAFC)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Text(
                text = "Help SettleIn match you with verified properties fitting your exact budget and preferences.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = SettleInTextSecondary,
                    lineHeight = 20.sp
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            SectionHeader(title = "1. Destination", icon = Icons.Rounded.LocationOn)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("City") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SettleInBluePrimary,
                        unfocusedBorderColor = Color(0xFFCBD5E1),
                        focusedTextColor = SettleInTextPrimary,
                        unfocusedTextColor = SettleInTextPrimary
                    ),
                    singleLine = true
                )
                OutlinedTextField(
                    value = preferredArea,
                    onValueChange = { preferredArea = it },
                    label = { Text("Preferred Area") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SettleInBluePrimary,
                        unfocusedBorderColor = Color(0xFFCBD5E1),
                        focusedTextColor = SettleInTextPrimary,
                        unfocusedTextColor = SettleInTextPrimary
                    ),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionHeader(title = "2. Accommodation Type")
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                accommodationOptions.forEach { type ->
                    val isSelected = selectedAccommodations.contains(type)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedAccommodations = if (isSelected) {
                                if (selectedAccommodations.size > 1) selectedAccommodations - type else selectedAccommodations
                            } else {
                                selectedAccommodations + type
                            }
                        },
                        label = { Text(type, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        leadingIcon = if (isSelected) {
                            {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        } else null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SettleInBlueLight,
                            selectedLabelColor = SettleInBlueDark,
                            selectedLeadingIconColor = SettleInBlueDark
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionHeader(title = "3. Monthly Budget")
            Spacer(modifier = Modifier.height(6.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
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
                            text = "Budget Range",
                            style = MaterialTheme.typography.bodyMedium.copy(color = SettleInTextSecondary)
                        )
                        Text(
                            text = "₹${budgetRange.start.toInt()} – ₹${budgetRange.endInclusive.toInt()}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = SettleInBluePrimary
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    RangeSlider(
                        value = budgetRange,
                        onValueChange = { budgetRange = it },
                        valueRange = 3000f..30000f,
                        steps = 27,
                        colors = SliderDefaults.colors(
                            thumbColor = SettleInBluePrimary,
                            activeTrackColor = SettleInBluePrimary,
                            inactiveTrackColor = SettleInBlueLight
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionHeader(title = "4. Preferred Location")
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                locationOptions.forEach { loc ->
                    val isSelected = selectedLocation == loc
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedLocation = loc },
                        label = { Text(loc, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SettleInBlueLight,
                            selectedLabelColor = SettleInBlueDark
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionHeader(title = "5. Room Preference")
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                roomOptions.forEach { room ->
                    val isSelected = selectedRoom == room
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedRoom = room },
                        label = { Text(room, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SettleInBlueLight,
                            selectedLabelColor = SettleInBlueDark
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionHeader(title = "6. Required Amenities", icon = Icons.Rounded.Tune)
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                amenityOptions.forEach { amenity ->
                    val isSelected = selectedAmenities.contains(amenity)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedAmenities = if (isSelected) {
                                selectedAmenities - amenity
                            } else {
                                selectedAmenities + amenity
                            }
                        },
                        label = { Text(amenity, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        leadingIcon = if (isSelected) {
                            {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        } else null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SettleInBlueLight,
                            selectedLabelColor = SettleInBlueDark,
                            selectedLeadingIconColor = SettleInBlueDark
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    icon: ImageVector? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SettleInBluePrimary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = SettleInTextPrimary,
                fontSize = 17.sp
            )
        )
    }
}
