package com.eato.foodcomparator.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eato.foodcomparator.data.model.*
import com.eato.foodcomparator.data.repository.FoodRepository
import com.eato.foodcomparator.data.repository.Result
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AIViewModel : ViewModel() {
    private val _recommendations = mutableStateOf<List<AIRecommendation>>(emptyList())
    val recommendations: State<List<AIRecommendation>> = _recommendations

    private val _userAnalytics = mutableStateOf<UserAnalytics>(UserAnalytics())
    val userAnalytics: State<UserAnalytics> = _userAnalytics

    private val _foodInsights = mutableStateOf<List<FoodInsight>>(emptyList())
    val foodInsights: State<List<FoodInsight>> = _foodInsights

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _popularFoods = mutableStateOf<List<FoodItem>>(emptyList())
    val popularFoods: State<List<FoodItem>> = _popularFoods

    private val repository = FoodRepository()

    init {
        loadAIRecommendations()
        loadUserAnalytics()
        loadFoodInsights()
    }

    private fun loadAIRecommendations() {
        viewModelScope.launch {
            _isLoading.value = true
            delay(1000) // Simulate API call
            
            // Load actual food items for recommendations
            loadPopularFoods()
            
            _isLoading.value = false
        }
    }

    private fun loadPopularFoods() {
        viewModelScope.launch {
            try {
                // Get actual food items from repository for various categories
                val burgerResult = repository.searchFoods("burger", "Burger")
                val burgerItems = when (burgerResult) {
                    is Result.Success -> burgerResult.data.take(3)
                    else -> emptyList()
                }

                val pizzaResult = repository.searchFoods("pizza", "Pizza")
                val pizzaItems = when (pizzaResult) {
                    is Result.Success -> pizzaResult.data.take(3)
                    else -> emptyList()
                }

                val biryaniResult = repository.searchFoods("biryani", "Biryani")
                val biryaniItems = when (biryaniResult) {
                    is Result.Success -> biryaniResult.data.take(3)
                    else -> emptyList()
                }

                val chickenResult = repository.searchFoods("chicken", "Chicken")
                val chickenItems = when (chickenResult) {
                    is Result.Success -> chickenResult.data.take(3)
                    else -> emptyList()
                }

                // Create fallback food items if API fails
                val fallbackBurgers = if (burgerItems.isEmpty()) {
                    listOf(
                        FoodItem(
                            id = "burger_1",
                            name = "Classic Beef Burger",
                            category = "Burger",
                            imageUrl = "",
                            description = "Juicy beef patty with fresh vegetables",
                            ingredients = "Beef, Lettuce, Tomato, Bun",
                            zomatoPrice = 189.0,
                            swiggyPrice = 234.0,
                            zeptoPrice = 210.0
                        ),
                        FoodItem(
                            id = "burger_2",
                            name = "Chicken Cheese Burger",
                            category = "Burger",
                            imageUrl = "",
                            description = "Grilled chicken with cheese and sauce",
                            ingredients = "Chicken, Cheese, Bun, Sauce",
                            zomatoPrice = 204.0,
                            swiggyPrice = 169.0,
                            zeptoPrice = 190.0
                        ),
                        FoodItem(
                            id = "burger_3",
                            name = "Veggie Delight Burger",
                            category = "Burger",
                            imageUrl = "",
                            description = "Plant-based patty with fresh veggies",
                            ingredients = "Veggie Patty, Lettuce, Tomato, Bun",
                            zomatoPrice = 174.0,
                            swiggyPrice = 160.0,
                            zeptoPrice = 149.0
                        )
                    )
                } else burgerItems

                val fallbackPizza = if (pizzaItems.isEmpty()) {
                    listOf(
                        FoodItem(
                            id = "pizza_1",
                            name = "Margherita Pizza",
                            category = "Pizza",
                            imageUrl = "",
                            description = "Classic pizza with tomato and mozzarella",
                            ingredients = "Dough, Tomato Sauce, Mozzarella",
                            zomatoPrice = 359.0,
                            swiggyPrice = 299.0,
                            zeptoPrice = 330.0
                        ),
                        FoodItem(
                            id = "pizza_2",
                            name = "Pepperoni Pizza",
                            category = "Pizza",
                            imageUrl = "",
                            description = "Spicy pepperoni with cheese",
                            ingredients = "Dough, Pepperoni, Cheese",
                            zomatoPrice = 349.0,
                            swiggyPrice = 424.0,
                            zeptoPrice = 380.0
                        ),
                        FoodItem(
                            id = "pizza_3",
                            name = "Veggie Supreme Pizza",
                            category = "Pizza",
                            imageUrl = "",
                            description = "Loaded with fresh vegetables",
                            ingredients = "Dough, Peppers, Onions, Olives",
                            zomatoPrice = 334.0,
                            swiggyPrice = 300.0,
                            zeptoPrice = 279.0
                        )
                    )
                } else pizzaItems

                // Create recommendations based on actual food items from the app
                _recommendations.value = listOf(
                    AIRecommendation(
                        id = "1",
                        title = "Popular Burgers",
                        description = "Best burger options available",
                        type = RecommendationType.BEST_PRICE,
                        foodItems = fallbackBurgers,
                        reasoning = "Based on current burger prices and availability"
                    ),
                    AIRecommendation(
                        id = "2", 
                        title = "Pizza Favorites",
                        description = "Top-rated pizza selections",
                        type = RecommendationType.TOP_RATED,
                        foodItems = fallbackPizza,
                        reasoning = "Selected based on customer ratings and reviews"
                    ),
                    AIRecommendation(
                        id = "3",
                        title = "Biryani Specialties",
                        description = "Authentic biryani preparations",
                        type = RecommendationType.TRENDING,
                        foodItems = biryaniItems.ifEmpty {
                            listOf(
                                FoodItem(
                                    id = "biryani_1",
                                    name = "Chicken Dum Biryani",
                                    category = "Biryani",
                                    imageUrl = "",
                                    description = "Traditional hyderabadi style biryani",
                                    ingredients = "Rice, Chicken, Spices",
                                    zomatoPrice = 349.0,
                                    swiggyPrice = 434.0,
                                    zeptoPrice = 400.0
                                ),
                                FoodItem(
                                    id = "biryani_2",
                                    name = "Veg Biryani",
                                    category = "Biryani",
                                    imageUrl = "",
                                    description = "Fragrant rice with mixed vegetables",
                                    ingredients = "Rice, Vegetables, Spices",
                                    zomatoPrice = 364.0,
                                    swiggyPrice = 299.0,
                                    zeptoPrice = 330.0
                                ),
                                FoodItem(
                                    id = "biryani_3",
                                    name = "Mutton Biryani",
                                    category = "Biryani",
                                    imageUrl = "",
                                    description = "Tender mutton pieces with aromatic rice",
                                    ingredients = "Rice, Mutton, Spices",
                                    zomatoPrice = 544.0,
                                    swiggyPrice = 500.0,
                                    zeptoPrice = 449.0
                                ),
                                FoodItem(
                                    id = "biryani_4",
                                    name = "Egg Biryani",
                                    category = "Biryani",
                                    imageUrl = "",
                                    description = "Flavorful rice with boiled eggs and spices",
                                    ingredients = "Rice, Eggs, Onions, Spices",
                                    zomatoPrice = 279.0,
                                    swiggyPrice = 329.0,
                                    zeptoPrice = 299.0
                                ),
                                FoodItem(
                                    id = "biryani_5",
                                    name = "Prawns Biryani",
                                    category = "Biryani",
                                    imageUrl = "",
                                    description = "Juicy prawns cooked with aromatic basmati rice",
                                    ingredients = "Rice, Prawns, Coconut, Spices",
                                    zomatoPrice = 449.0,
                                    swiggyPrice = 519.0,
                                    zeptoPrice = 479.0
                                ),
                                FoodItem(
                                    id = "biryani_6",
                                    name = "Mushroom Biryani",
                                    category = "Biryani",
                                    imageUrl = "",
                                    description = "Earthy mushrooms with fragrant spiced rice",
                                    ingredients = "Rice, Mushrooms, Herbs, Spices",
                                    zomatoPrice = 319.0,
                                    swiggyPrice = 379.0,
                                    zeptoPrice = 349.0
                                )
                            )
                        },
                        reasoning = "Trending biryani dishes in your area"
                    ),
                    AIRecommendation(
                        id = "4",
                        title = "Chicken Delights",
                        description = "Premium chicken preparations",
                        type = RecommendationType.PERSONALIZED,
                        foodItems = chickenItems.ifEmpty {
                            listOf(
                                FoodItem(
                                    id = "chicken_1",
                                    name = "Butter Chicken",
                                    category = "Chicken",
                                    imageUrl = "",
                                    description = "Creamy tomato curry with tender chicken",
                                    ingredients = "Chicken, Butter, Tomato, Cream",
                                    zomatoPrice = 289.0,
                                    swiggyPrice = 359.0,
                                    zeptoPrice = 320.0
                                ),
                                FoodItem(
                                    id = "chicken_2",
                                    name = "Chicken Tikka",
                                    category = "Chicken",
                                    imageUrl = "",
                                    description = "Grilled chicken in spicy marinade",
                                    ingredients = "Chicken, Spices, Yogurt",
                                    zomatoPrice = 314.0,
                                    swiggyPrice = 259.0,
                                    zeptoPrice = 280.0
                                ),
                                FoodItem(
                                    id = "chicken_3",
                                    name = "Chicken Manchurian",
                                    category = "Chicken",
                                    imageUrl = "",
                                    description = "Indo-Chinese style chicken dish",
                                    ingredients = "Chicken, Cornflour, Sauces",
                                    zomatoPrice = 284.0,
                                    swiggyPrice = 260.0,
                                    zeptoPrice = 239.0
                                )
                            )
                        },
                        reasoning = "Based on your preference for protein-rich dishes"
                    )
                )
                
            } catch (e: Exception) {
                // Fallback to ensure we always have recommendations
                _recommendations.value = listOf(
                    AIRecommendation(
                        id = "fallback_1",
                        title = "Popular Picks",
                        description = "Best food options available",
                        type = RecommendationType.BEST_PRICE,
                        foodItems = listOf(
                            FoodItem(
                                id = "fallback_1",
                                name = "Butter Chicken",
                                category = "Chicken",
                                imageUrl = "",
                                description = "Creamy tomato curry with tender chicken",
                                ingredients = "Chicken, Butter, Tomato, Cream",
                                zomatoPrice = 289.0,
                                swiggyPrice = 359.0,
                                zeptoPrice = 320.0
                            )
                        ),
                        reasoning = "Handpicked popular dishes"
                    )
                )
            }
        }
    }

    private fun loadUserAnalytics() {
        viewModelScope.launch {
            _userAnalytics.value = UserAnalytics(
                totalOrders = 47,
                favoriteCuisine = "Italian",
                averageOrderValue = 285.50,
                totalSavings = 1250.75,
                mostUsedPlatform = "Zomato",
                preferredDeliveryTime = "7:00 PM - 9:00 PM",
                orderFrequency = mapOf(
                    "Monday" to 8,
                    "Tuesday" to 6,
                    "Wednesday" to 7,
                    "Thursday" to 9,
                    "Friday" to 12,
                    "Saturday" to 15,
                    "Sunday" to 10
                ),
                platformUsage = mapOf(
                    "Zomato" to 20,
                    "Swiggy" to 18,
                    "Zepto" to 9
                )
            )
        }
    }

    private fun loadFoodInsights() {
        viewModelScope.launch {
            _foodInsights.value = listOf(
                FoodInsight(
                    category = "Pizza",
                    averagePrice = 299.0,
                    priceTrend = "down",
                    trendPercentage = -5.2,
                    bestPlatform = "Swiggy",
                    popularItems = listOf("Margherita", "Pepperoni", "Farmhouse")
                ),
                FoodInsight(
                    category = "Biryani",
                    averagePrice = 349.0,
                    priceTrend = "up",
                    trendPercentage = 8.7,
                    bestPlatform = "Zomato",
                    popularItems = listOf("Hyderabadi", "Chicken Dum", "Veg Biryani")
                ),
                FoodInsight(
                    category = "Burger",
                    averagePrice = 189.0,
                    priceTrend = "stable",
                    trendPercentage = 0.5,
                    bestPlatform = "Zepto",
                    popularItems = listOf("Classic Burger", "Cheese Burger", "Veggie Delight")
                ),
                FoodInsight(
                    category = "Chinese",
                    averagePrice = 259.0,
                    priceTrend = "down",
                    trendPercentage = -3.1,
                    bestPlatform = "Swiggy",
                    popularItems = listOf("Noodles", "Manchurian", "Fried Rice")
                ),
                FoodInsight(
                    category = "Desserts",
                    averagePrice = 149.0,
                    priceTrend = "up",
                    trendPercentage = 6.8,
                    bestPlatform = "Zomato",
                    popularItems = listOf("Ice Cream", "Gulab Jamun", "Brownie")
                )
            )
        }
    }

    fun refreshRecommendations() {
        loadAIRecommendations()
    }

    fun refreshAnalytics() {
        loadUserAnalytics()
    }

    // Helper functions to get restaurant data
    private fun getBestPriceRestaurants(): List<Restaurant> {
        return listOf(
            Restaurant(
                id = "r1",
                name = "Pizza Hut Express",
                platform = "Swiggy",
                rating = 4.2,
                deliveryTime = 25,
                deliveryFee = 0.0,
                minOrder = 199.0,
                cuisine = listOf("Italian", "Pizza"),
                location = "Delhi",
                imageUrl = "",
                hasFreeDelivery = true
            ),
            Restaurant(
                id = "r2", 
                name = "Biryani Paradise",
                platform = "Zomato",
                rating = 4.5,
                deliveryTime = 35,
                deliveryFee = 29.0,
                minOrder = 249.0,
                cuisine = listOf("Mughlai", "Biryani"),
                location = "Delhi",
                imageUrl = ""
            )
        )
    }

    private fun getFastDeliveryRestaurants(): List<Restaurant> {
        return listOf(
            Restaurant(
                id = "r3",
                name = "Quick Bites",
                platform = "Zepto",
                rating = 4.0,
                deliveryTime = 15,
                deliveryFee = 19.0,
                minOrder = 99.0,
                cuisine = listOf("Fast Food", "Snacks"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            Restaurant(
                id = "r4",
                name = "Burger King",
                platform = "Swiggy",
                rating = 4.3,
                deliveryTime = 20,
                deliveryFee = 0.0,
                minOrder = 149.0,
                cuisine = listOf("American", "Burger"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true,
                hasFreeDelivery = true
            )
        )
    }

    private fun getTopRatedRestaurants(): List<Restaurant> {
        return listOf(
            Restaurant(
                id = "r5",
                name = "The Leela Palace",
                platform = "Zomato",
                rating = 4.8,
                deliveryTime = 45,
                deliveryFee = 49.0,
                minOrder = 500.0,
                cuisine = listOf("Fine Dining", "Indian"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true
            ),
            Restaurant(
                id = "r6",
                name = "Olive Bar & Kitchen",
                platform = "Swiggy",
                rating = 4.7,
                deliveryTime = 40,
                deliveryFee = 39.0,
                minOrder = 400.0,
                cuisine = listOf("Mediterranean", "European"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true
            )
        )
    }

    private fun getTrendingRestaurants(): List<Restaurant> {
        return listOf(
            Restaurant(
                id = "r7",
                name = "Chaayos",
                platform = "Zepto",
                rating = 4.4,
                deliveryTime = 18,
                deliveryFee = 15.0,
                minOrder = 149.0,
                cuisine = listOf("Cafe", "Tea"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            Restaurant(
                id = "r8",
                name = "Wow! Momo",
                platform = "Swiggy",
                rating = 4.1,
                deliveryTime = 22,
                deliveryFee = 0.0,
                minOrder = 199.0,
                cuisine = listOf("Tibetan", "Street Food"),
                location = "Delhi",
                imageUrl = "",
                hasFreeDelivery = true
            )
        )
    }

    private fun getPersonalizedRestaurants(): List<Restaurant> {
        return listOf(
            Restaurant(
                id = "r9",
                name = "Domino's Pizza",
                platform = "Zomato",
                rating = 4.3,
                deliveryTime = 30,
                deliveryFee = 0.0,
                minOrder = 299.0,
                cuisine = listOf("Italian", "Pizza"),
                location = "Delhi",
                imageUrl = "",
                hasFreeDelivery = true
            ),
            Restaurant(
                id = "r10",
                name = "KFC",
                platform = "Swiggy",
                rating = 4.2,
                deliveryTime = 25,
                deliveryFee = 19.0,
                minOrder = 249.0,
                cuisine = listOf("American", "Fast Food"),
                location = "Delhi",
                imageUrl = ""
            )
        )
    }
}
