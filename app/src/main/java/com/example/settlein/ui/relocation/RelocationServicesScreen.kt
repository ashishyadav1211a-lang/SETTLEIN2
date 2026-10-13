package com.example.settlein.ui.relocation

import android.widget.Toast
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Chair
import androidx.compose.material.icons.outlined.Wifi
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.settlein.ui.theme.SettleInBlueDark
import com.example.settlein.ui.theme.SettleInBluePrimary
import com.example.settlein.ui.theme.SettleInTextPrimary
import com.example.settlein.ui.theme.SettleInTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RelocationServicesScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Relocation Services",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = SettleInTextPrimary,
                            fontSize = 20.sp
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
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Banner: "You're almost settled!"
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEBF3FE)),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(0.6f)
                    ) {
                        Text(
                            text = "SettleIn",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = SettleInBluePrimary,
                                fontSize = 13.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "You're almost settled!",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = SettleInTextPrimary,
                                fontSize = 21.sp,
                                lineHeight = 26.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Get everything you need for your new home.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SettleInTextSecondary,
                                fontSize = 12.sp,
                                lineHeight = 16.sp
                            )
                        )
                    }

                    // Traveler silhouette illustration on right
                    Canvas(
                        modifier = Modifier
                            .size(110.dp)
                            .align(Alignment.BottomEnd)
                    ) {
                        val w = size.width
                        val h = size.height

                        // Traveler head & backpack
                        drawCircle(
                            color = Color(0xFF1E293B),
                            radius = 16f,
                            center = Offset(w * 0.7f, h * 0.45f)
                        )
                        drawRoundRect(
                            color = Color(0xFF2563EB),
                            topLeft = Offset(w * 0.55f, h * 0.55f),
                            size = Size(35f, 45f),
                            cornerRadius = CornerRadius(8f, 8f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Section Header
            Column {
                Text(
                    text = "Our Relocation Services",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = SettleInTextPrimary,
                        fontSize = 18.sp
                    )
                )
                Text(
                    text = "Everything you need, all in one place.",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = SettleInTextSecondary,
                        fontSize = 13.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Grid of Services (2 columns for top 4, 1 full width for 5th)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // 1. Moving
                ServiceCard(
                    modifier = Modifier.weight(1f),
                    title = "Moving",
                    description = "Book trusted moving services for a hassle-free relocation.",
                    icon = Icons.Outlined.LocalShipping,
                    iconBgColor = Color(0xFFEBF3FE),
                    iconTintColor = Color(0xFF2563EB),
                    cardBgColor = Color(0xFFF0F6FF),
                    actionText = "Book Service",
                    actionColor = Color(0xFF2563EB),
                    onClick = { Toast.makeText(context, "Opening Moving & Packers booking...", Toast.LENGTH_SHORT).show() }
                )

                // 2. Rental Agreement
                ServiceCard(
                    modifier = Modifier.weight(1f),
                    title = "Rental Agreement",
                    description = "Get your rental agreement quickly and securely.",
                    icon = Icons.Outlined.Description,
                    iconBgColor = Color(0xFFF3E8FF),
                    iconTintColor = Color(0xFF7C3AED),
                    cardBgColor = Color(0xFFFBF5FF),
                    actionText = "Get Started",
                    actionColor = Color(0xFF7C3AED),
                    onClick = { Toast.makeText(context, "Opening Rental Agreement portal...", Toast.LENGTH_SHORT).show() }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // 3. Internet / Wi-Fi
                ServiceCard(
                    modifier = Modifier.weight(1f),
                    title = "Internet / Wi-Fi",
                    description = "Choose the best plans and get connected at your new home.",
                    icon = Icons.Outlined.Wifi,
                    iconBgColor = Color(0xFFECFDF5),
                    iconTintColor = Color(0xFF059669),
                    cardBgColor = Color(0xFFF2FBF7),
                    actionText = "Explore Plans",
                    actionColor = Color(0xFF059669),
                    onClick = { Toast.makeText(context, "Loading Wi-Fi & Broadband plans...", Toast.LENGTH_SHORT).show() }
                )

                // 4. Furniture
                ServiceCard(
                    modifier = Modifier.weight(1f),
                    title = "Furniture",
                    description = "Rent or buy furniture and essentials for your space.",
                    icon = Icons.Outlined.Chair,
                    iconBgColor = Color(0xFFFEF3C7),
                    iconTintColor = Color(0xFFD97706),
                    cardBgColor = Color(0xFFFFFBEB),
                    actionText = "Explore",
                    actionColor = Color(0xFFD97706),
                    onClick = { Toast.makeText(context, "Opening Furniture & Appliance rentals...", Toast.LENGTH_SHORT).show() }
                )
            }

            // 5. Food / Mess
            ServiceCardFullWidth(
                title = "Food / Mess",
                description = "Find messes and tiffin services near your accommodation.",
                icon = Icons.Outlined.Restaurant,
                iconBgColor = Color(0xFFFEE2E2),
                iconTintColor = Color(0xFFDC2626),
                cardBgColor = Color(0xFFFFF5F5),
                actionText = "Find Food",
                actionColor = Color(0xFFDC2626),
                onClick = { Toast.makeText(context, "Finding nearby tiffins and messes...", Toast.LENGTH_SHORT).show() }
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ServiceCard(
    modifier: Modifier = Modifier,
    title: String,
    description: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconTintColor: Color,
    cardBgColor: Color,
    actionText: String,
    actionColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cardBgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = iconBgColor
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTintColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = SettleInTextPrimary
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = SettleInTextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 17.sp
                ),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onClick() }
            ) {
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = actionColor,
                        fontSize = 13.sp
                    )
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = actionColor,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
private fun ServiceCardFullWidth(
    title: String,
    description: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconTintColor: Color,
    cardBgColor: Color,
    actionText: String,
    actionColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cardBgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = iconBgColor
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTintColor,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = SettleInTextPrimary
                    )
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = SettleInTextSecondary,
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = actionText,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = actionColor,
                            fontSize = 13.sp
                        )
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = actionColor,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}
