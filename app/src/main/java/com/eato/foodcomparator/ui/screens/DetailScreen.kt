package com.eato.foodcomparator.ui.screens

import android.util.Log
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.eato.foodcomparator.data.model.FoodItem
import com.eato.foodcomparator.ui.components.LoadingSpinner
import com.eato.foodcomparator.ui.components.ErrorView
import com.eato.foodcomparator.ui.theme.*
import com.eato.foodcomparator.viewmodel.FoodViewModel

@Composable
fun DetailScreen(
    foodId: String,
    viewModel: FoodViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToOrderConfirmation: (platform: String, foodName: String, price: Double) -> Unit
) {
    val uiState = viewModel.uiState
    val context = LocalContext.current

    LaunchedEffect(foodId) {
        Log.d("DetailScreen", "Loading detail for foodId: $foodId")
        Log.d("DetailScreen", "Current selectedFood: ${uiState.selectedFood?.id}")
        if (uiState.selectedFood?.id != foodId) {
            Log.d("DetailScreen", "Loading new food detail")
            viewModel.loadFoodDetail(foodId)
        } else {
            Log.d("DetailScreen", "Using existing selectedFood")
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF4F46E5),
                            Color(0xFF7C3AED)
                        )
                    )
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .statusBarsPadding(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier
                        .background(
                            Color.White.copy(alpha = 0.2f),
                            CircleShape
                        )
                        .size(40.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
                
                Text(
                    text = "Food Details",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                
                Spacer(modifier = Modifier.width(40.dp))
            }
        }

        if (uiState.isLoadingDetail && uiState.selectedFood == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                LoadingSpinner()
            }
        } else if (uiState.detailError != null && uiState.selectedFood == null) {
            Box(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                ErrorView(
                    message = uiState.detailError ?: "Unknown error occurred",
                    onRetry = { viewModel.loadFoodDetail(foodId) }
                )
            }
        } else {
            uiState.selectedFood?.let { food ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(top = 240.dp)
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .offset(y = -50.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            if (food.imageUrl.isNotBlank()) {
                                AsyncImage(
                                    model = food.imageUrl,
                                    contentDescription = food.name,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color(0xFFF3F4F6)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "🍽️",
                                        fontSize = 48.sp
                                    )
                                }
                            }

                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = food.name,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1F2937)
                                )
                                
                                Text(
                                    text = food.description ?: "Delicious food item",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF6B7280)
                                )
                                
                                Surface(
                                    modifier = Modifier.width(120.dp),
                                    shape = RoundedCornerShape(20.dp),
                                    color = Color(0xFFF3F4F6)
                                ) {
                                    Text(
                                        text = food.category,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF374151)
                                    )
                                }
                            }

                            if (food.ingredients.isNotBlank()) {
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Ingredients",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1F2937)
                                    )
                                    
                                    Text(
                                        text = food.ingredients,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFF6B7280)
                                    )
                                }
                            }
                        }
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(
                                text = "Price Comparison",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1F2937)
                            )

                            listOf(
                                Triple("Zomato", food.zomatoPrice, ZomatoColor),
                                Triple("Swiggy", food.swiggyPrice, SwiggyColor),
                                Triple("Zepto", food.zeptoPrice, ZeptoColor)
                            ).forEach { (platform, price, color) ->
                                val isCheapest = platform == food.cheapestPlatform
                                
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(40.dp)
                                                .background(color.copy(alpha = 0.1f), CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = platform.first().toString(),
                                                color = color,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        
                                        Column {
                                            Text(
                                                text = platform,
                                                fontWeight = FontWeight.SemiBold,
                                                color = Color(0xFF1F2937)
                                            )
                                            if (isCheapest) {
                                                Text(
                                                    text = "Best Price",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = Color(0xFF059669),
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }
                                    
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Text(
                                            text = "₹${price.toInt()}",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 18.sp,
                                            color = if (isCheapest) Color(0xFF059669) else Color(0xFF1F2937)
                                        )
                                        
                                        Button(
                                            onClick = { onNavigateToOrderConfirmation(platform, food.name, price) },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (isCheapest) color else Color(0xFFF3F4F6),
                                                contentColor = if (isCheapest) Color.White else color
                                            ),
                                            shape = RoundedCornerShape(8.dp),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                            modifier = Modifier.height(36.dp)
                                        ) {
                                            Text(
                                                text = "Order",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                                
                                if (platform != "Zepto") {
                                    HorizontalDivider(color = Color(0xFFF3F4F6))
                                }
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}
