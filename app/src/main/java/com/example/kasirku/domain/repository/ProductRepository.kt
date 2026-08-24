package com.example.kasirku.domain.repository

import com.example.kasirku.domain.model.Category
import com.example.kasirku.domain.model.Product

/**
 * Interface defining Product Repository Contract (Clean Architecture / Abstraction).
 */
interface ProductRepository {
    fun getProducts(): List<Product>
    fun searchProducts(query: String, category: Category): List<Product>
    fun getProductById(id: Int): Product?
}
