package com.eato.foodcomparator.data.repository

import com.eato.foodcomparator.data.model.*

class RestaurantRepository {
    
    fun getAllRestaurants(): List<Restaurant> {
        return listOf(
            // Pizza Restaurants
            Restaurant(
                id = "pizza_hut_1",
                name = "Pizza Hut",
                platform = "Zomato",
                rating = 4.3,
                deliveryTime = 35,
                deliveryFee = 29.0,
                minOrder = 299.0,
                cuisine = listOf("Italian", "Pizza", "Fast Food"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true,
                hasFreeDelivery = false
            ),
            Restaurant(
                id = "dominos_1",
                name = "Domino's Pizza",
                platform = "Swiggy",
                rating = 4.2,
                deliveryTime = 30,
                deliveryFee = 0.0,
                minOrder = 299.0,
                cuisine = listOf("Italian", "Pizza"),
                location = "Delhi",
                imageUrl = "",
                hasFreeDelivery = true
            ),
            Restaurant(
                id = "papa_johns_1",
                name = "Papa John's",
                platform = "Zepto",
                rating = 4.1,
                deliveryTime = 25,
                deliveryFee = 19.0,
                minOrder = 249.0,
                cuisine = listOf("Italian", "Pizza"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // Biryani Restaurants
            Restaurant(
                id = "paradise_biryani_1",
                name = "Paradise Biryani",
                platform = "Zomato",
                rating = 4.6,
                deliveryTime = 40,
                deliveryFee = 39.0,
                minOrder = 349.0,
                cuisine = listOf("Mughlai", "Biryani", "Hyderabadi"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true
            ),
            Restaurant(
                id = "biryani_blues_1",
                name = "Biryani Blues",
                platform = "Swiggy",
                rating = 4.4,
                deliveryTime = 35,
                deliveryFee = 29.0,
                minOrder = 299.0,
                cuisine = listOf("Mughlai", "Biryani"),
                location = "Delhi",
                imageUrl = ""
            ),
            Restaurant(
                id = "biryani_king_1",
                name = "Biryani King",
                platform = "Zepto",
                rating = 4.0,
                deliveryTime = 20,
                deliveryFee = 15.0,
                minOrder = 199.0,
                cuisine = listOf("Mughlai", "Biryani"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // Burger Restaurants
            Restaurant(
                id = "burger_king_1",
                name = "Burger King",
                platform = "Zomato",
                rating = 4.2,
                deliveryTime = 25,
                deliveryFee = 0.0,
                minOrder = 149.0,
                cuisine = listOf("American", "Burger", "Fast Food"),
                location = "Delhi",
                imageUrl = "",
                hasFreeDelivery = true,
                isFastDelivery = true
            ),
            Restaurant(
                id = "mcdonalds_1",
                name = "McDonald's",
                platform = "Swiggy",
                rating = 4.1,
                deliveryTime = 20,
                deliveryFee = 19.0,
                minOrder = 199.0,
                cuisine = listOf("American", "Burger", "Fast Food"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            Restaurant(
                id = "kfc_1",
                name = "KFC",
                platform = "Zepto",
                rating = 4.3,
                deliveryTime = 22,
                deliveryFee = 15.0,
                minOrder = 249.0,
                cuisine = listOf("American", "Fast Food", "Chicken"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // Chinese Restaurants
            Restaurant(
                id = "mainland_china_1",
                name = "Mainland China",
                platform = "Zomato",
                rating = 4.5,
                deliveryTime = 45,
                deliveryFee = 49.0,
                minOrder = 399.0,
                cuisine = listOf("Chinese", "Asian", "Fine Dining"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true
            ),
            Restaurant(
                id = "chinese_wok_1",
                name = "Chinese Wok",
                platform = "Swiggy",
                rating = 4.0,
                deliveryTime = 30,
                deliveryFee = 29.0,
                minOrder = 249.0,
                cuisine = listOf("Chinese", "Asian"),
                location = "Delhi",
                imageUrl = ""
            ),
            Restaurant(
                id = "wok_on_fire_1",
                name = "Wok On Fire",
                platform = "Zepto",
                rating = 3.9,
                deliveryTime = 25,
                deliveryFee = 19.0,
                minOrder = 199.0,
                cuisine = listOf("Chinese", "Asian"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // North Indian Restaurants
            Restaurant(
                id = "punabi_rasoi_1",
                name = "Punabi Rasoi",
                platform = "Zomato",
                rating = 4.4,
                deliveryTime = 35,
                deliveryFee = 29.0,
                minOrder = 299.0,
                cuisine = listOf("North Indian", "Punjabi", "Mughlai"),
                location = "Delhi",
                imageUrl = ""
            ),
            Restaurant(
                id = "dilli_wala_1",
                name = "Dilli Wala",
                platform = "Swiggy",
                rating = 4.2,
                deliveryTime = 30,
                deliveryFee = 0.0,
                minOrder = 249.0,
                cuisine = listOf("North Indian", "Street Food"),
                location = "Delhi",
                imageUrl = "",
                hasFreeDelivery = true
            ),
            Restaurant(
                id = "curry_point_1",
                name = "Curry Point",
                platform = "Zepto",
                rating = 3.8,
                deliveryTime = 20,
                deliveryFee = 15.0,
                minOrder = 149.0,
                cuisine = listOf("North Indian", "Curry"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // South Indian Restaurants
            Restaurant(
                id = "sagar_ratna_1",
                name = "Sagar Ratna",
                platform = "Zomato",
                rating = 4.3,
                deliveryTime = 30,
                deliveryFee = 29.0,
                minOrder = 199.0,
                cuisine = listOf("South Indian", "Vegetarian"),
                location = "Delhi",
                imageUrl = ""
            ),
            Restaurant(
                id = "murugan_idli_1",
                name = "Murugan Idli Shop",
                platform = "Swiggy",
                rating = 4.1,
                deliveryTime = 25,
                deliveryFee = 19.0,
                minOrder = 149.0,
                cuisine = listOf("South Indian", "Tamil"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // Cafe & Quick Bites
            Restaurant(
                id = "chaayos_1",
                name = "Chaayos",
                platform = "Zepto",
                rating = 4.4,
                deliveryTime = 18,
                deliveryFee = 15.0,
                minOrder = 99.0,
                cuisine = listOf("Cafe", "Tea", "Snacks"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            Restaurant(
                id = "starbucks_1",
                name = "Starbucks",
                platform = "Zomato",
                rating = 4.2,
                deliveryTime = 25,
                deliveryFee = 39.0,
                minOrder = 299.0,
                cuisine = listOf("Cafe", "Coffee", "International"),
                location = "Delhi",
                imageUrl = ""
            ),
            Restaurant(
                id = "cafe_coffee_day_1",
                name = "Cafe Coffee Day",
                platform = "Swiggy",
                rating = 3.9,
                deliveryTime = 20,
                deliveryFee = 19.0,
                minOrder = 149.0,
                cuisine = listOf("Cafe", "Coffee"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // Dessert Shops
            Restaurant(
                id = "baskin_robbins_1",
                name = "Baskin Robbins",
                platform = "Zomato",
                rating = 4.3,
                deliveryTime = 30,
                deliveryFee = 29.0,
                minOrder = 199.0,
                cuisine = listOf("Ice Cream", "Desserts"),
                location = "Delhi",
                imageUrl = ""
            ),
            Restaurant(
                id = "gelato_italiano_1",
                name = "Gelato Italiano",
                platform = "Swiggy",
                rating = 4.5,
                deliveryTime = 35,
                deliveryFee = 39.0,
                minOrder = 249.0,
                cuisine = listOf("Ice Cream", "Italian"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true
            ),
            Restaurant(
                id = "sweet_truth_1",
                name = "Sweet Truth",
                platform = "Zepto",
                rating = 4.1,
                deliveryTime = 20,
                deliveryFee = 15.0,
                minOrder = 149.0,
                cuisine = listOf("Desserts", "Cake"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // Street Food & Snacks
            Restaurant(
                id = "wow_momo_1",
                name = "Wow! Momo",
                platform = "Swiggy",
                rating = 4.1,
                deliveryTime = 22,
                deliveryFee = 0.0,
                minOrder = 199.0,
                cuisine = listOf("Tibetan", "Street Food", "Snacks"),
                location = "Delhi",
                imageUrl = "",
                hasFreeDelivery = true
            ),
            Restaurant(
                id = "gopal_ji_1",
                name = "Gopal Ji",
                platform = "Zepto",
                rating = 4.0,
                deliveryTime = 18,
                deliveryFee = 15.0,
                minOrder = 99.0,
                cuisine = listOf("Street Food", "Snacks", "Chat"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            
            // Fine Dining
            Restaurant(
                id = "leela_palace_1",
                name = "The Leela Palace",
                platform = "Zomato",
                rating = 4.8,
                deliveryTime = 50,
                deliveryFee = 99.0,
                minOrder = 800.0,
                cuisine = listOf("Fine Dining", "Indian", "International"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true
            ),
            Restaurant(
                id = "olive_bar_1",
                name = "Olive Bar & Kitchen",
                platform = "Swiggy",
                rating = 4.7,
                deliveryTime = 45,
                deliveryFee = 79.0,
                minOrder = 600.0,
                cuisine = listOf("Mediterranean", "European", "Fine Dining"),
                location = "Delhi",
                imageUrl = "",
                isTopRated = true
            ),
            
            // Healthy Food
            Restaurant(
                id = "eat_fit_1",
                name = "EatFit",
                platform = "Zepto",
                rating = 4.2,
                deliveryTime = 20,
                deliveryFee = 19.0,
                minOrder = 199.0,
                cuisine = listOf("Healthy", "Salads", "Fitness"),
                location = "Delhi",
                imageUrl = "",
                isFastDelivery = true
            ),
            Restaurant(
                id = "salad_days_1",
                name = "Salad Days",
                platform = "Swiggy",
                rating = 4.3,
                deliveryTime = 25,
                deliveryFee = 29.0,
                minOrder = 249.0,
                cuisine = listOf("Healthy", "Salads", "Vegetarian"),
                location = "Delhi",
                imageUrl = ""
            )
        )
    }
    
    fun getRestaurantsByCuisine(cuisine: String): List<Restaurant> {
        return getAllRestaurants().filter { 
            it.cuisine.any { c -> c.equals(cuisine, ignoreCase = true) } 
        }
    }
    
    fun getRestaurantsByPlatform(platform: String): List<Restaurant> {
        return getAllRestaurants().filter { it.platform.equals(platform, ignoreCase = true) }
    }
    
    fun getTopRatedRestaurants(): List<Restaurant> {
        return getAllRestaurants().filter { it.isTopRated }.sortedByDescending { it.rating }
    }
    
    fun getFastDeliveryRestaurants(): List<Restaurant> {
        return getAllRestaurants().filter { it.isFastDelivery }.sortedBy { it.deliveryTime }
    }
    
    fun getFreeDeliveryRestaurants(): List<Restaurant> {
        return getAllRestaurants().filter { it.hasFreeDelivery }
    }
    
    fun getRestaurantById(id: String): Restaurant? {
        return getAllRestaurants().find { it.id == id }
    }
}
