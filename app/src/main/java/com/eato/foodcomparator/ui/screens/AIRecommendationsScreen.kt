package com.eato.foodcomparator.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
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
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.eato.foodcomparator.data.model.*
import com.eato.foodcomparator.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIRecommendationsScreen(
    aiViewModel: com.eato.foodcomparator.viewmodel.AIViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToFoodDetail: (String) -> Unit
) {
    val recommendations by aiViewModel.recommendations
    val isLoading by aiViewModel.isLoading

    Box(modifier = Modifier.fillMaxSize()) {
        // Background gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF6366F1),
                            Color(0xFF8B5CF6)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(20.dp)
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.95f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        Color.White,
                                        Color(0xFF6366F1).copy(alpha = 0.1f)
                                    )
                                ),
                                CircleShape
                            )
                            .size(48.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFF6366F1),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "🍽️ Food Suggestions",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A2E)
                    )
                    Spacer(modifier = Modifier.width(48.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(48.dp),
                            color = Color.White,
                            strokeWidth = 3.dp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Loading food suggestions...",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White
                        )
                    }
                }
            } else if (recommendations.isNotEmpty()) {
                // Recommendations List
                recommendations.forEachIndexed { index, recommendation ->
                    var isVisible by remember { mutableStateOf(false) }
                    val scale by animateFloatAsState(
                        targetValue = if (isVisible) 1f else 0.8f,
                        animationSpec = tween(
                            durationMillis = 500,
                            delayMillis = index * 100,
                            easing = LinearOutSlowInEasing
                        ),
                        label = "card_scale_$index"
                    )

                    LaunchedEffect(Unit) {
                        isVisible = true
                    }

                    RecommendationCard(
                        recommendation = recommendation,
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .scale(scale),
                        onNavigateToFoodDetail = onNavigateToFoodDetail
                    )
                }
            } else {
                // Empty state or no recommendations
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            Icons.Default.RestaurantMenu,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.7f),
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = "No food suggestions available",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Text(
                            text = "Try searching for specific food items",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RecommendationCard(
    recommendation: AIRecommendation,
    modifier: Modifier = Modifier,
    onNavigateToFoodDetail: (String) -> Unit
) {
    val cardColor = when (recommendation.type) {
        RecommendationType.BEST_PRICE -> Color(0xFF10B981)
        RecommendationType.FAST_DELIVERY -> Color(0xFF3B82F6)
        RecommendationType.TOP_RATED -> Color(0xFFF59E0B)
        RecommendationType.TRENDING -> Color(0xFFEF4444)
        RecommendationType.PERSONALIZED -> Color(0xFF8B5CF6)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            cardColor.copy(alpha = 0.1f),
                            RoundedCornerShape(12.dp)
                        )
                        .padding(12.dp)
                ) {
                    Icon(
                        getRecommendationIcon(recommendation.type),
                        contentDescription = null,
                        tint = cardColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = recommendation.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A2E)
                    )
                    Text(
                        text = recommendation.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF6C757D)
                    )
                }
                recommendation.savings?.let { savings ->
                    Box(
                        modifier = Modifier
                            .background(
                                Color(0xFF10B981).copy(alpha = 0.1f),
                                RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "Save ₹$savings",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF10B981)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Reasoning
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    Icons.Default.Lightbulb,
                    contentDescription = null,
                    tint = cardColor.copy(alpha = 0.7f),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = recommendation.reasoning,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF6C757D)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Food Items
            recommendation.foodItems?.let { foodItems ->
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    foodItems.take(3).forEach { foodItem ->
                        FoodItemRow(
                            foodItem = foodItem,
                            onNavigateToFoodDetail = onNavigateToFoodDetail
                        )
                    }
                }

                if (foodItems.size > 3) {
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(
                        onClick = { /* Show more */ },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "View ${foodItems.size - 3} more items",
                            style = MaterialTheme.typography.labelMedium,
                            color = cardColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FoodItemRow(
    foodItem: FoodItem,
    onNavigateToFoodDetail: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { 
                onNavigateToFoodDetail(foodItem.id)
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8F9FA)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = foodItem.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A2E)
                )
                Text(
                    text = foodItem.description.take(50) + if (foodItem.description.length > 50) "..." else "",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF6C757D),
                    maxLines = 1
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Best on ${foodItem.cheapestPlatform}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF10B981)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "•",
                        color = Color(0xFF6C757D)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "₹${String.format("%.0f", foodItem.cheapestPrice)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF1A1A2E)
                    )
                    if (foodItem.savings > 0) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "•",
                            color = Color(0xFF6C757D)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Save ₹${String.format("%.0f", foodItem.savings)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF10B981)
                        )
                    }
                }
            }
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color(0xFF6C757D)
            )
        }
    }
}

@Composable
private fun getRecommendationIcon(type: RecommendationType) = when (type) {
    RecommendationType.BEST_PRICE -> Icons.Default.LocalOffer
    RecommendationType.FAST_DELIVERY -> Icons.Default.Timer
    RecommendationType.TOP_RATED -> Icons.Default.Star
    RecommendationType.TRENDING -> Icons.Default.Whatshot
    RecommendationType.PERSONALIZED -> Icons.Default.Favorite
}
