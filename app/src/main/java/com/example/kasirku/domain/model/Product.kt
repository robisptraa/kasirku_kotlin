package com.example.kasirku.domain.model

/**
 * Domain model for Product / Menu item.
 * Demonstrates OOP Data Class.
 */
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val category: Category,
    val description: String,
    val isAvailable: Boolean = true
)
