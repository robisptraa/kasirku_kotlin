package com.example.kasirku.domain.usecase

import com.example.kasirku.domain.model.Category
import com.example.kasirku.domain.model.Product
import com.example.kasirku.domain.repository.ProductRepository

/**
 * UseCase for searching and filtering products list.
 */
class GetProductsUseCase(
    private val repository: ProductRepository
) {
    fun execute(query: String = "", category: Category = Category.ALL): List<Product> {
        return repository.searchProducts(query, category)
    }
}
