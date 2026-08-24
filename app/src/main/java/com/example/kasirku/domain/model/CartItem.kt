package com.example.kasirku.domain.model

/**
 * Domain model for CartItem.
 * Encapsulates quantity and subtotal calculation function.
 */
data class CartItem(
    val product: Product,
    val quantity: Int
) {
    /**
     * Business logic method to calculate item subtotal.
     * Required by OOP & Exam specifications.
     */
    fun calculateSubtotal(): Double {
        return product.price * quantity
    }
}
