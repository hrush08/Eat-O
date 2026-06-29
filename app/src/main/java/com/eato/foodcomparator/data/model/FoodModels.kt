package com.eato.foodcomparator.data.model

import com.google.gson.annotations.SerializedName

// --- MealDB API Response Models ---

data class MealDbResponse(
    @SerializedName("meals") val meals: List<MealDto>?
)

data class MealDto(
    @SerializedName("idMeal") val idMeal: String,
    @SerializedName("strMeal") val strMeal: String,
    @SerializedName("strCategory") val strCategory: String? = null,
    @SerializedName("strArea") val strArea: String? = null,
    @SerializedName("strInstructions") val strInstructions: String? = null,
    @SerializedName("strMealThumb") val strMealThumb: String? = null,
    @SerializedName("strTags") val strTags: String? = null,
    @SerializedName("strIngredient1") val strIngredient1: String? = null,
    @SerializedName("strIngredient2") val strIngredient2: String? = null,
    @SerializedName("strIngredient3") val strIngredient3: String? = null,
    val strIngredients: List<String>? = null,
    val strMeasures: List<String>? = null
)

data class CategoryDbResponse(
    @SerializedName("categories") val categories: List<CategoryDto>?
)

data class CategoryDto(
    @SerializedName("idCategory") val idCategory: String,
    @SerializedName("strCategory") val strCategory: String,
    @SerializedName("strCategoryThumb") val strCategoryThumb: String?,
    @SerializedName("strCategoryDescription") val strCategoryDescription: String?
)

// --- App Domain Models ---

data class FoodItem(
    val id: String,
    val name: String,
    val category: String,
    val imageUrl: String,
    val description: String,
    val ingredients: String,
    val zomatoPrice: Double,
    val swiggyPrice: Double,
    val zeptoPrice: Double
) {
    val cheapestPlatform: String
        get() {
            val min = minOf(zomatoPrice, swiggyPrice, zeptoPrice)
            return when (min) {
                zomatoPrice -> "Zomato"
                swiggyPrice -> "Swiggy"
                else -> "Zepto"
            }
        }

    val cheapestPrice: Double
        get() = minOf(zomatoPrice, swiggyPrice, zeptoPrice)

    val savings: Double
        get() = maxOf(zomatoPrice, swiggyPrice, zeptoPrice) - cheapestPrice
}

// Map from MealDto to FoodItem with simulated prices
fun MealDto.toFoodItem(): FoodItem {
    val basePrice = generateBasePrice(strMeal)
    
    val ingredientsList = if (!strIngredients.isNullOrEmpty()) {
        strIngredients
    } else {
        listOfNotNull(strIngredient1, strIngredient2, strIngredient3)
    }.filter { it.isNotBlank() }

    return FoodItem(
        id = idMeal,
        name = strMeal,
        category = strCategory ?: "Miscellaneous",
        imageUrl = strMealThumb ?: "",
        description = strInstructions?.take(200)?.plus("...") ?: "A delicious meal.",
        ingredients = ingredientsList.joinToString(", "),
        zomatoPrice = simulatePrice(basePrice, "zomato"),
        swiggyPrice = simulatePrice(basePrice, "swiggy"),
        zeptoPrice = simulatePrice(basePrice, "zepto")
    )
}

private fun generateBasePrice(name: String): Double {
    val hash = name.hashCode().toLong()
    val seed = Math.abs(hash) % 300
    return 80.0 + seed // Base price between ₹80 and ₹380
}

private fun simulatePrice(basePrice: Double, platform: String): Double {
    val multiplier = when (platform) {
        "zomato" -> 0.9 + (Math.random() * 0.4)   // 0.9x – 1.3x
        "swiggy" -> 0.85 + (Math.random() * 0.45)  // 0.85x – 1.3x
        "zepto"  -> 0.8 + (Math.random() * 0.5)    // 0.8x – 1.3x
        else -> 1.0
    }
    return Math.round(basePrice * multiplier * 100.0) / 100.0
}
