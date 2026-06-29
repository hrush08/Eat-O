package com.eato.foodcomparator.data.model

data class Restaurant(
    val id: String,
    val name: String,
    val platform: String,
    val rating: Double,
    val deliveryTime: Int, // in minutes
    val deliveryFee: Double,
    val minOrder: Double,
    val cuisine: List<String>,
    val location: String,
    val imageUrl: String = "",
    val isTopRated: Boolean = false,
    val isFastDelivery: Boolean = false,
    val hasFreeDelivery: Boolean = false
)

data class AIRecommendation(
    val id: String,
    val title: String,
    val description: String,
    val type: RecommendationType,
    val restaurants: List<Restaurant>? = null,
    val foodItems: List<FoodItem>? = null,
    val savings: Double? = null,
    val reasoning: String
)

enum class RecommendationType {
    BEST_PRICE, FAST_DELIVERY, TOP_RATED, TRENDING, PERSONALIZED
}

data class UserAnalytics(
    val totalOrders: Int = 0,
    val favoriteCuisine: String = "",
    val averageOrderValue: Double = 0.0,
    val totalSavings: Double = 0.0,
    val mostUsedPlatform: String = "",
    val preferredDeliveryTime: String = "",
    val orderFrequency: Map<String, Int> = emptyMap(),
    val platformUsage: Map<String, Int> = emptyMap()
)

data class FoodInsight(
    val category: String,
    val averagePrice: Double,
    val priceTrend: String, // "up", "down", "stable"
    val trendPercentage: Double,
    val bestPlatform: String,
    val popularItems: List<String>
)
