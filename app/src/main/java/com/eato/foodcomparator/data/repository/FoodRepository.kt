package com.eato.foodcomparator.data.repository

import com.eato.foodcomparator.data.api.RetrofitClient
import com.eato.foodcomparator.data.model.FoodItem
import com.eato.foodcomparator.data.model.MealDto
import com.eato.foodcomparator.data.model.toFoodItem

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

class FoodRepository {

    private val apiService = RetrofitClient.instance

    suspend fun searchFoods(query: String, category: String): Result<List<FoodItem>> {
        return try {
            val initialMeals: List<MealDto> = if (query.isNotBlank()) {
                // First try exact search
                val exactResponse = apiService.searchMeals(query)
                val exactMeals = exactResponse.meals
                
                // Special handling for biryani - filter out non-biryani items
                val filteredMeals = if (query.lowercase().contains("biryani")) {
                    exactMeals?.filter { 
                        it.strMeal?.lowercase()?.contains("biryani") == true 
                    } ?: emptyList()
                } else {
                    exactMeals ?: emptyList()
                }
                
                if (!filteredMeals.isNullOrEmpty()) {
                    // If exact search returns results, try to find more variations
                    val allMeals = filteredMeals.toMutableList()
                    
                    // Try variations of the search term
                    val variations = getFoodVariations(query.lowercase())
                    variations.forEach { variation ->
                        try {
                            val variationResponse = apiService.searchMeals(variation)
                            val variationMeals = variationResponse.meals
                            if (!variationMeals.isNullOrEmpty()) {
                                // For biryani, also filter variations
                                val filteredVariations = if (query.lowercase().contains("biryani")) {
                                    variationMeals.filter { 
                                        it.strMeal?.lowercase()?.contains("biryani") == true 
                                    }
                                } else {
                                    variationMeals
                                }
                                
                                // Add only unique meals
                                filteredVariations.forEach { meal ->
                                    if (allMeals.none { it.idMeal == meal.idMeal }) {
                                        allMeals.add(meal)
                                    }
                                }
                            }
                        } catch (e: Exception) {
                            // Continue with other variations if one fails
                        }
                    }
                    allMeals
                } else {
                    // Try variations if exact search fails
                    val variations = getFoodVariations(query.lowercase())
                    var found: List<MealDto>? = null
                    
                    for (variation in variations) {
                        try {
                            val variationResponse = apiService.searchMeals(variation)
                            val variationMeals = variationResponse.meals
                            if (!variationMeals.isNullOrEmpty()) {
                                found = variationMeals
                                break
                            }
                        } catch (e: Exception) {
                            // Continue with next variation
                        }
                    }
                    
                    found ?: apiService.searchMeals("chicken").meals ?: emptyList()
                }
            } else if (category != "All" && category.isNotBlank()) {
                apiService.getMealsByCategory(category).meals ?: emptyList()
            } else {
                apiService.searchMeals("a").meals ?: emptyList()
            }

            if (initialMeals.isEmpty()) {
                // Add fallback results for common searches
                if (query.lowercase() == "biryani") {
                    val fallbackBiryaniItems = listOf(
                        MealDto(
                            idMeal = "biryani_1",
                            strMeal = "Chicken Dum Biryani",
                            strCategory = "Biryani",
                            strArea = "Indian",
                            strInstructions = "Traditional hyderabadi style biryani with aromatic rice and tender chicken",
                            strMealThumb = "",
                            strIngredients = listOf("Rice", "Chicken", "Yogurt", "Onions", "Spices"),
                            strMeasures = listOf("2 cups", "500g", "1 cup", "2 large", "to taste")
                        ),
                        MealDto(
                            idMeal = "biryani_2", 
                            strMeal = "Mutton Biryani",
                            strCategory = "Biryani",
                            strArea = "Indian",
                            strInstructions = "Tender mutton pieces cooked with aromatic basmati rice",
                            strMealThumb = "",
                            strIngredients = listOf("Rice", "Mutton", "Yogurt", "Onions", "Spices"),
                            strMeasures = listOf("2 cups", "400g", "1 cup", "2 large", "to taste")
                        ),
                        MealDto(
                            idMeal = "biryani_3",
                            strMeal = "Veg Biryani", 
                            strCategory = "Biryani",
                            strArea = "Indian",
                            strInstructions = "Fragrant rice with mixed vegetables and aromatic spices",
                            strMealThumb = "",
                            strIngredients = listOf("Rice", "Vegetables", "Yogurt", "Onions", "Spices"),
                            strMeasures = listOf("2 cups", "200g", "1 cup", "2 large", "to taste")
                        ),
                        MealDto(
                            idMeal = "biryani_4",
                            strMeal = "Egg Biryani",
                            strCategory = "Biryani", 
                            strArea = "Indian",
                            strInstructions = "Flavorful rice with boiled eggs and spices",
                            strMealThumb = "",
                            strIngredients = listOf("Rice", "Eggs", "Onions", "Spices"),
                            strMeasures = listOf("2 cups", "4 eggs", "2 large", "to taste")
                        ),
                        MealDto(
                            idMeal = "biryani_5",
                            strMeal = "Prawns Biryani",
                            strCategory = "Biryani",
                            strArea = "Indian", 
                            strInstructions = "Juicy prawns cooked with aromatic basmati rice",
                            strMealThumb = "",
                            strIngredients = listOf("Rice", "Prawns", "Coconut", "Spices"),
                            strMeasures = listOf("2 cups", "300g", "1 cup", "to taste")
                        ),
                        MealDto(
                            idMeal = "biryani_6",
                            strMeal = "Mushroom Biryani",
                            strCategory = "Biryani",
                            strArea = "Indian",
                            strInstructions = "Earthy mushrooms with fragrant spiced rice",
                            strMealThumb = "",
                            strIngredients = listOf("Rice", "Mushrooms", "Herbs", "Spices"),
                            strMeasures = listOf("2 cups", "200g", "2 tbsp", "to taste")
                        )
                    )
                    return Result.Success(fallbackBiryaniItems.map { it.toFoodItem() })
                }
                return Result.Error("No food items found. Try a different search.")
            }

            // For category-only search, we need to fetch full details because filter.php returns limited data
            val fullMeals = if (query.isBlank() && category != "All" && category.isNotBlank()) {
                initialMeals.take(10).map { meal ->
                    try {
                        val detail = apiService.getMealById(meal.idMeal)
                        detail.meals?.firstOrNull() ?: meal
                    } catch (e: Exception) {
                        meal
                    }
                }
            } else {
                initialMeals
            }
            
            Result.Success(fullMeals.map { it.toFoodItem() })
        } catch (e: Exception) {
            Result.Error("Network error: ${e.localizedMessage ?: "Please check your internet connection."}")
        }
    }
    
    private fun getFoodVariations(query: String): List<String> {
        return when (query) {
            "burger" -> listOf("beef burger", "chicken burger", "lamb burger", "veggie burger", "cheese burger", "bacon burger")
            "pizza" -> listOf("cheese pizza", "pepperoni pizza", "veg pizza", "chicken pizza", "margherita pizza")
            "biryani" -> listOf(
                "chicken biryani", "mutton biryani", "veg biryani", "beef biryani", 
                "egg biryani", "prawns biryani", "mushroom biryani", "hyderabadi biryani",
                "dum biryani", "kashmiri biryani", "lucknowi biryani", " Kolkata biryani"
            )
            "pasta" -> listOf("spaghetti", "penne", "fusilli", "macaroni", "lasagna")
            "noodles" -> listOf("ramen", "udon", "soba", "spaghetti", "pasta")
            "momos" -> listOf("steamed momos", "fried momos", "chicken momos", "veg momos")
            else -> listOf(query)
        }
    }

    suspend fun getFoodById(id: String): Result<FoodItem> {
        return try {
            val response = apiService.getMealById(id)
            val meal = response.meals?.firstOrNull()
            if (meal != null) {
                Result.Success(meal.toFoodItem())
            } else {
                Result.Error("Food item not found.")
            }
        } catch (e: Exception) {
            Result.Error("Network error: ${e.localizedMessage ?: "Please check your internet connection."}")
        }
    }

    suspend fun getCategories(): Result<List<String>> {
        return try {
            val response = apiService.getCategories()
            // Using a hardcoded list of common categories as fallback or addition
            val meatCategories = listOf("All", "Chicken", "Beef", "Lamb", "Mutton", "Pork", "Seafood", "Vegetarian")
            Result.Success(meatCategories)
        } catch (e: Exception) {
            Result.Success(listOf("All", "Chicken", "Beef", "Lamb", "Mutton", "Pork", "Seafood", "Vegetarian"))
        }
    }
}
