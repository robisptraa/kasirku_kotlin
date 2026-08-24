package com.example.kasirku.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kasirku.data.repository.ProductRepositoryImpl
import com.example.kasirku.domain.model.Category
import com.example.kasirku.domain.model.Product
import com.example.kasirku.domain.repository.ProductRepository
import com.example.kasirku.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for Product/Menu List screen with search and filter.
 */
class MenuViewModel(
    private val productRepository: ProductRepository = ProductRepositoryImpl()
) : ViewModel() {

    private val getProductsUseCase = GetProductsUseCase(productRepository)

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow(Category.ALL)
    val selectedCategory: StateFlow<Category> = _selectedCategory.asStateFlow()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    init {
        updateProductList()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        updateProductList()
    }

    fun onCategorySelect(category: Category) {
        _selectedCategory.value = category
        updateProductList()
    }

    private fun updateProductList() {
        _products.value = getProductsUseCase.execute(
            query = _searchQuery.value,
            category = _selectedCategory.value
        )
    }
}
