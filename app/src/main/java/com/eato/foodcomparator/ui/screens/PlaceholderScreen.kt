package com.eato.foodcomparator.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.eato.foodcomparator.data.model.FoodItem
import com.eato.foodcomparator.ui.components.LoadingSpinner
import com.eato.foodcomparator.ui.components.ErrorView
import com.eato.foodcomparator.ui.theme.*

@Composable
fun PlaceholderScreen(
    onNavigateBack: () -> Unit,
    onNavigateToFoodDetail: (String) -> Unit,
    onNavigateToOrderConfirmation: (platform: String, foodName: String, price: Double) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EatoBackground)
            .verticalScroll(rememberScrollState())
    ) {
        // Top bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color(0xFF1A1A2E), Color(0xFF16213E))
                    )
                )
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Column(modifier = Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "🤖 AI Recommendations",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
                Text(
                    text = "Analytics Dashboard",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Stats Overview Cards
            Text(
                text = "📊 Analytics Overview",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = EatoOnSurface
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard("₹2,450", "Total Saved", "💰", EatoGreen, modifier = Modifier.weight(1f))
                StatCard("47", "Searches", "🔍", EatoBlue, modifier = Modifier.weight(1f))
                StatCard("12", "Orders", "🛒", EatoOrange, modifier = Modifier.weight(1f))
            }

            // Simulated Chart
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = EatoSurface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "📈 Weekly Savings Trend",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = EatoOnSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    // Simulated bar chart
                    val weekData = listOf(
                        Triple("Mon", 0.4f, EatoOrange),
                        Triple("Tue", 0.7f, EatoOrange),
                        Triple("Wed", 0.5f, EatoOrange),
                        Triple("Thu", 0.9f, EatoGreen),
                        Triple("Fri", 0.65f, EatoOrange),
                        Triple("Sat", 1.0f, EatoGreen),
                        Triple("Sun", 0.8f, EatoOrange)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        weekData.forEach { (day, fraction, color) ->
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height((100 * fraction).dp)
                                        .background(color.copy(alpha = 0.85f), RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = day,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EatoGray,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            // Platform Preference
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = EatoSurface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🎯 Platform Performance",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = EatoOnSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    listOf(
                        Triple("Zomato", 0.72f, ZomatoColor),
                        Triple("Swiggy", 0.58f, SwiggyColor),
                        Triple("Zepto", 0.85f, ZeptoColor)
                    ).forEach { (platform, score, color) ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = platform,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = EatoOnSurface
                                )
                                Text(
                                    text = "${(score * 100).toInt()}% value score",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EatoGray
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .background(EatoDivider, RoundedCornerShape(4.dp))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(score)
                                        .fillMaxHeight()
                                        .background(color, RoundedCornerShape(4.dp))
                                )
                            }
                        }
                    }
                }
            }

            // AI Recommendations List
            Text(
                text = "🤖 AI Picks for You",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = EatoOnSurface
            )

            val aiPicks = listOf(
                Triple("burger", "🍔", "Classic Beef Burger"),
                Triple("pizza", "🍕", "Margherita Pizza"),
                Triple("chicken biryani", "🍛", "Chicken Dum Biryani")
            )

            aiPicks.forEach { (searchQuery, emoji, foodName) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { 
                            // Set search query and navigate to results
                            onNavigateToFoodDetail(searchQuery)
                        },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = EatoSurface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(EatoOrange.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = emoji, fontSize = 22.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = foodName,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = EatoOnSurface
                            )
                            Text(
                                text = "View all options & prices",
                                style = MaterialTheme.typography.labelSmall,
                                color = EatoGreen
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(EatoLightGray, RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "AI ✨",
                                style = MaterialTheme.typography.labelSmall,
                                color = EatoPurple,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Notification Settings Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(EatoPurple.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = EatoPurple)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Price Alerts",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = EatoOnSurface
                        )
                        Text(
                            text = "Get notified when prices drop",
                            style = MaterialTheme.typography.labelSmall,
                            color = EatoGray
                        )
                    }
                    Switch(
                        checked = true,
                        onCheckedChange = {},
                        colors = SwitchDefaults.colors(checkedThumbColor = EatoPurple, checkedTrackColor = EatoPurple.copy(alpha = 0.4f))
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, emoji: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = emoji, fontSize = 22.sp)
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = color
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = EatoGray,
                textAlign = TextAlign.Center
            )
        }
    }
}
