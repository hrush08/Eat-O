package com.eato.foodcomparator.data.api

import com.eato.foodcomparator.data.model.CategoryDbResponse
import com.eato.foodcomparator.data.model.MealDbResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealDbApiService {

    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") searchQuery: String
    ): MealDbResponse

    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): MealDbResponse

    @GET("categories.php")
    suspend fun getCategories(): CategoryDbResponse

    @GET("lookup.php")
    suspend fun getMealById(
        @Query("i") id: String
    ): MealDbResponse
}
