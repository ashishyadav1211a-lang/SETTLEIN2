package com.example.settlein.ui.welcome

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.settlein.R
import com.example.settlein.ui.theme.SettleInBlueDark
import com.example.settlein.ui.theme.SettleInBluePrimary
import com.example.settlein.ui.theme.SettleInTextPrimary
import com.example.settlein.ui.theme.SettleInTextSecondary

@Composable
fun WelcomeScreen(
    onSelectStudent: () -> Unit,
    onSelectOwner: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF9FE))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 36.dp,
                    bottom = 24.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Logo Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Canvas(
                    modifier = Modifier.size(40.dp)
                ) {
                    val w = size.width
                    val h = size.height

                    val roofPath = Path().apply {
                        moveTo(w * 0.5f, h * 0.1f)
                        lineTo(w * 0.85f, h * 0.4f)
                        lineTo(w * 0.75f, h * 0.4f)
                        lineTo(w * 0.5f, h * 0.18f)
                        lineTo(w * 0.25f, h * 0.4f)
                        lineTo(w * 0.15f, h * 0.4f)
                        close()
                    }

                    drawPath(
                        roofPath,
                        color = SettleInBlueDark
                    )

                    drawRect(
                        color = SettleInBlueDark,
                        topLeft = Offset(
                            w * 0.28f,
                            h * 0.4f
                        ),
                        size = Size(
                            w * 0.44f,
                            h * 0.35f
                        )
                    )

                    drawRect(
                        color = Color.White,
                        topLeft = Offset(
                            w * 0.38f,
                            h * 0.48f
                        ),
                        size = Size(
                            w * 0.1f,
                            h * 0.12f
                        )
                    )

                    drawRect(
                        color = Color.White,
                        topLeft = Offset(
                            w * 0.52f,
                            h * 0.48f
                        ),
                        size = Size(
                            w * 0.1f,
                            h * 0.12f
                        )
                    )

                    val swooshPath = Path().apply {
                        moveTo(
                            w * 0.15f,
                            h * 0.85f
                        )

                        quadraticTo(
                            w * 0.5f,
                            h * 0.7f,
                            w * 0.9f,
                            h * 0.85f
                        )
                    }

                    drawPath(
                        path = swooshPath,
                        color = SettleInBluePrimary,
                        style = Stroke(width = 5f)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "SettleIn",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = SettleInBlueDark,
                        fontSize = 32.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Title
            Text(
                text = "Welcome to SettleIn",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = SettleInTextPrimary,
                    fontSize = 28.sp,
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Subtitle
            Text(
                text = "Find a place that fits your budget,\nlifestyle and needs — and get help\nsettling into your new city.",
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = SettleInTextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                ),
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Role Selection Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                // Card 1: Student / Looking for a place
                RoleCardWithIllustration(
                    modifier = Modifier.weight(1f),
                    title = "I’m Looking\nfor a Place",
                    description = "Find verified properties, compare, and book your next home.",
                    icon = Icons.Rounded.School,
                    cardBgColor = Color(0xFFEBF3FE),
                    iconBgColor = Color.White,
                    iconTintColor = SettleInBluePrimary,
                    buttonColor = SettleInBluePrimary,
                    buttonText = "Continue",
                    illustrationType = "student",
                    onClick = onSelectStudent
                )

                // Card 2: Owner
                RoleCardWithIllustration(
                    modifier = Modifier.weight(1f),
                    title = "I’m an Owner",
                    description = "List your property, reach genuine students and tenants.",
                    icon = Icons.Rounded.Home,
                    cardBgColor = Color(0xFFF3E8FF),
                    iconBgColor = Color.White,
                    iconTintColor = Color(0xFF6552FE),
                    buttonColor = Color(0xFF6552FE),
                    buttonText = "Continue",
                    illustrationType = "owner",
                    onClick = onSelectOwner
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Trust Badges Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TrustBadgeItem(
                    icon = Icons.Rounded.CheckCircle,
                    label = "Verified\nListings",
                    iconColor = Color(0xFF10B981),
                    bgColor = Color(0xFFDCFCE7)
                )

                TrustBadgeItem(
                    icon = Icons.Rounded.Groups,
                    label = "Trusted\nCommunity",
                    iconColor = SettleInBluePrimary,
                    bgColor = Color(0xFFDBEAFE)
                )

                TrustBadgeItem(
                    icon = Icons.Rounded.Bolt,
                    label = "Easy\nBooking",
                    iconColor = Color(0xFF7C3AED),
                    bgColor = Color(0xFFF3E8FF)
                )

                TrustBadgeItem(
                    icon = Icons.Rounded.Favorite,
                    label = "Complete\nRelocation\nSupport",
                    iconColor = Color(0xFFEF4444),
                    bgColor = Color(0xFFFEE2E2)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RoleCardWithIllustration(
    modifier: Modifier = Modifier,
    title: String,
    description: String,
    icon: ImageVector,
    cardBgColor: Color,
    iconBgColor: Color,
    iconTintColor: Color,
    buttonColor: Color,
    buttonText: String,
    illustrationType: String,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardBgColor
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {

            // Role Icon
            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = iconBgColor,
                shadowElevation = 1.dp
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

            Spacer(modifier = Modifier.height(12.dp))

            // Title
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 17.sp,
                    color = SettleInTextPrimary,
                    lineHeight = 21.sp
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Description
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = SettleInTextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 16.sp
                ),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Illustration
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(95.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {

                if (illustrationType == "student") {

                    // REAL STUDENT IMAGE
                    Image(
                        painter = painterResource(
                            id = R.drawable.student_illustration
                        ),
                        contentDescription = "Student looking for a place",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )

                } else {

                    // OWNER ILLUSTRATION
                    Canvas(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        val w = size.width
                        val h = size.height

                        // Villa House with For Rent Sign
                        val houseColor = Color.White
                        val roofColor = Color(0xFF3B82F6)

                        // House Roof
                        val roof = Path().apply {
                            moveTo(
                                w * 0.15f,
                                h * 0.35f
                            )

                            lineTo(
                                w * 0.65f,
                                h * 0.15f
                            )

                            lineTo(
                                w * 0.85f,
                                h * 0.35f
                            )

                            close()
                        }

                        drawPath(
                            roof,
                            color = roofColor
                        )

                        // House Walls
                        drawRect(
                            color = houseColor,
                            topLeft = Offset(
                                w * 0.2f,
                                h * 0.35f
                            ),
                            size = Size(
                                w * 0.6f,
                                h * 0.55f
                            )
                        )

                        // Windows
                        drawRect(
                            color = Color(0xFF93C5FD),
                            topLeft = Offset(
                                w * 0.28f,
                                h * 0.42f
                            ),
                            size = Size(
                                w * 0.18f,
                                h * 0.2f
                            )
                        )

                        // FOR RENT Signboard
                        drawRect(
                            color = Color(0xFF6552FE),
                            topLeft = Offset(
                                w * 0.72f,
                                h * 0.45f
                            ),
                            size = Size(
                                w * 0.24f,
                                h * 0.32f
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Continue Button
            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(22.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonColor
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = buttonText,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun TrustBadgeItem(
    icon: ImageVector,
    label: String,
    iconColor: Color,
    bgColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(78.dp)
    ) {

        Surface(
            modifier = Modifier.size(46.dp),
            shape = CircleShape,
            color = bgColor
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = SettleInTextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 14.sp
            )
        )
    }
}