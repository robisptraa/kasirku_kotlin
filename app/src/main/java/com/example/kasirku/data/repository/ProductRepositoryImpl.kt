package com.example.kasirku.data.repository

import com.example.kasirku.data.datasource.DummyDataSource
import com.example.kasirku.domain.model.Category
import com.example.kasirku.domain.model.Product
import com.example.kasirku.domain.repository.ProductRepository


class ProductRepositoryImpl(
    private val dataSource: DummyDataSource = DummyDataSource
) : ProductRepository {

    override fun getProducts(): List<Product> {
        return dataSource.products
    }

    override fun searchProducts(query: String, category: Category): List<Product> {
        return dataSource.products.filter { product ->
            val matchesCategory = (category == Category.ALL || product.category == category)
            val matchesQuery = query.isBlank() || product.name.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
    }

    override fun getProductById(id: Int): Product? {
        return dataSource.products.find { it.id == id }
    }
}
