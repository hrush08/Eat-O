package com.eato.foodcomparator.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eato.foodcomparator.data.model.FoodItem
import com.eato.foodcomparator.data.repository.FoodRepository
import com.eato.foodcomparator.data.repository.Result
import kotlinx.coroutines.launch

data class FoodUiState(
    val isLoading: Boolean = false,
    val foodItems: List<FoodItem> = emptyList(),
    val error: String? = null,
    val searchQuery: String = "",
    val selectedCategory: String = "All",
    val categories: List<String> = listOf("All"),
    val selectedFood: FoodItem? = null,
    val isLoadingDetail: Boolean = false,
    val detailError: String? = null,
    val categoriesLoading: Boolean = false
)

class FoodViewModel : ViewModel() {

    private val repository = FoodRepository()

    var uiState by mutableStateOf(FoodUiState())
        private set

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            uiState = uiState.copy(categoriesLoading = true)
            when (val result = repository.getCategories()) {
                is Result.Success -> {
                    uiState = uiState.copy(
                        categories = result.data,
                        categoriesLoading = false
                    )
                }
                is Result.Error -> {
                    uiState = uiState.copy(categoriesLoading = false)
                }
                is Result.Loading -> {}
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        uiState = uiState.copy(searchQuery = query)
    }

    fun onCategorySelected(category: String) {
        uiState = uiState.copy(selectedCategory = category)
    }

    fun searchFoods() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, error = null, foodItems = emptyList())
            when (val result = repository.searchFoods(
                query = uiState.searchQuery,
                category = uiState.selectedCategory
            )) {
                is Result.Success -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        foodItems = result.data,
                        error = null
                    )
                }
                is Result.Error -> {
                    uiState = uiState.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Result.Loading -> {}
            }
        }
    }

    fun selectFood(food: FoodItem) {
        uiState = uiState.copy(selectedFood = food)
    }

    fun loadFoodDetail(id: String) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoadingDetail = true, detailError = null)
            when (val result = repository.getFoodById(id)) {
                is Result.Success -> {
                    uiState = uiState.copy(
                        isLoadingDetail = false,
                        selectedFood = result.data,
                        detailError = null
                    )
                }
                is Result.Error -> {
                    uiState = uiState.copy(
                        isLoadingDetail = false,
                        detailError = result.message
                    )
                }
                is Result.Loading -> {}
            }
        }
    }

    fun clearError() {
        uiState = uiState.copy(error = null)
    }
}
