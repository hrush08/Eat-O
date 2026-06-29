package com.eato.foodcomparator.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.eato.foodcomparator.data.model.FoodItem
import com.eato.foodcomparator.ui.components.*
import com.eato.foodcomparator.ui.theme.*
import com.eato.foodcomparator.viewmodel.FoodViewModel

@Composable
fun ResultsScreen(
    viewModel: FoodViewModel,
    onNavigateToDetail: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    val uiState = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EatoBackground)
    ) {
        EatoTopBar(
            title = "Eat'O",
            subtitle = "Price Comparison Results",
            onBack = onNavigateBack
        )

        // Search summary bar
        if (uiState.searchQuery.isNotBlank() || uiState.selectedCategory != "All") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Search, contentDescription = null, tint = EatoGray, modifier = Modifier.size(16.dp))
                if (uiState.searchQuery.isNotBlank()) {
                    FilterChip(
                        selected = true,
                        onClick = {},
                        label = { Text(uiState.searchQuery, style = MaterialTheme.typography.labelSmall) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = EatoOrange.copy(alpha = 0.15f))
                    )
                }
                if (uiState.selectedCategory != "All") {
                    FilterChip(
                        selected = true,
                        onClick = {},
                        label = { Text(uiState.selectedCategory, style = MaterialTheme.typography.labelSmall) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = EatoBlue.copy(alpha = 0.15f))
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                if (!uiState.isLoading && uiState.foodItems.isNotEmpty()) {
                    Text(
                        text = "${uiState.foodItems.size} found",
                        style = MaterialTheme.typography.labelSmall,
                        color = EatoGray
                    )
                }
            }
            HorizontalDivider(color = EatoDivider)
        }

        when {
            uiState.isLoading -> LoadingSpinner("Comparing prices across platforms...")
            uiState.error != null -> ErrorView(
                message = uiState.error!!,
                onRetry = { viewModel.searchFoods() }
            )
            uiState.foodItems.isEmpty() -> EmptyResultsView()
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        // Stats header
                        val cheapestCount = mapOf(
                            "Zomato" to uiState.foodItems.count { it.cheapestPlatform == "Zomato" },
                            "Swiggy" to uiState.foodItems.count { it.cheapestPlatform == "Swiggy" },
                            "Zepto" to uiState.foodItems.count { it.cheapestPlatform == "Zepto" }
                        )
                        val topPlatform = cheapestCount.maxByOrNull { it.value }?.key ?: "Zomato"

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = "📊 Quick Insight",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White.copy(alpha = 0.7f)
                                    )
                                    Text(
                                        text = "$topPlatform wins most deals",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    cheapestCount.forEach { (platform, count) ->
                                        val color = when (platform) {
                                            "Zomato" -> ZomatoColor
                                            "Swiggy" -> SwiggyColor
                                            else -> ZeptoColor
                                        }
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = "$count",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = color
                                            )
                                            Text(
                                                text = platform.take(3),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White.copy(alpha = 0.6f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    itemsIndexed(uiState.foodItems) { index, food ->
                        AnimatedFoodCard(
                            food = food,
                            index = index,
                            onClick = {
                                Log.d("ResultsScreen", "Clicked on food: ${food.name}, ID: ${food.id}")
                                viewModel.selectFood(food)
                                Log.d("ResultsScreen", "Navigating to detail for ID: ${food.id}")
                                onNavigateToDetail(food.id)
                            }
                        )
                    }

                    item { Spacer(modifier = Modifier.height(8.dp)) }
                }
            }
        }
    }
}

@Composable
private fun AnimatedFoodCard(food: FoodItem, index: Int, onClick: () -> Unit) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(index * 60L)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300)) + slideInVertically(
            initialOffsetY = { 40 },
            animationSpec = tween(300)
        )
    ) {
        FoodResultCard(food = food, onClick = onClick)
    }
}

@Composable
private fun FoodResultCard(food: FoodItem, onClick: () -> Unit) {
    val cheapestColor = when (food.cheapestPlatform) {
        "Zomato" -> ZomatoColor
        "Swiggy" -> SwiggyColor
        "Zepto" -> ZeptoColor
        else -> EatoGreen
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = EatoSurface)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Top section: image + name
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Food image
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(EatoLightGray)
                ) {
                    AsyncImage(
                        model = food.imageUrl,
                        contentDescription = food.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Name + category + badge
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = food.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = EatoOnSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .background(EatoOrange.copy(alpha = 0.12f), RoundedCornerShape(6.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = food.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = EatoOrange,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Best price banner
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .background(cheapestColor.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(text = "💎", fontSize = 12.sp)
                        Text(
                            text = "Best deal: ${food.cheapestPlatform} · ₹${String.format("%.0f", food.cheapestPrice)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = cheapestColor,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (food.savings > 0) {
                        Text(
                            text = "Save ₹${String.format("%.0f", food.savings)} vs most expensive",
                            style = MaterialTheme.typography.labelSmall,
                            color = EatoGray
                        )
                    }
                }
            }

            HorizontalDivider(color = EatoDivider, modifier = Modifier.padding(horizontal = 12.dp))

            // Platform prices row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    Triple("Zomato", food.zomatoPrice, ZomatoColor),
                    Triple("Swiggy", food.swiggyPrice, SwiggyColor),
                    Triple("Zepto", food.zeptoPrice, ZeptoColor)
                ).forEach { (platform, price, color) ->
                    val isCheapest = platform == food.cheapestPlatform
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                if (isCheapest) color.copy(alpha = 0.12f) else Color.Transparent,
                                RoundedCornerShape(10.dp)
                            )
                            .border(
                                width = if (isCheapest) 2.dp else 0.dp,
                                color = if (isCheapest) color else Color.Transparent,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .padding(vertical = 8.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = platform,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isCheapest) color else EatoGray,
                            fontWeight = if (isCheapest) FontWeight.Bold else FontWeight.Normal
                        )
                        Text(
                            text = "₹${String.format("%.0f", price)}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isCheapest) color else EatoOnSurface
                        )
                        if (isCheapest) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(text = "💎", color = color, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Text(
                                    text = "Best", 
                                    color = color, 
                                    fontSize = 8.sp, 
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Tap to view more
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(EatoLightGray.copy(alpha = 0.5f))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Tap to order from any platform • Best deal highlighted",
                    style = MaterialTheme.typography.labelSmall,
                    color = EatoGray
                )
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = EatoGray,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
private fun EmptyResultsView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(32.dp)
        ) {
            Text(text = "🍽️", fontSize = 56.sp)
            Text(
                text = "No Results Found",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = EatoOnSurface
            )
            Text(
                text = "Try searching for something like \"Chicken\", \"Pizza\" or \"Pasta\"",
                style = MaterialTheme.typography.bodyMedium,
                color = EatoGray,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}
