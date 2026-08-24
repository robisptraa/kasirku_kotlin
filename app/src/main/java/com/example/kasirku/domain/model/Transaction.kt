package com.example.kasirku.domain.model

/**
 * Domain model representing a completed POS transaction.
 */
data class Transaction(
    val id: String,
    val date: String,
    val cashierName: String,
    val items: List<CartItem>,
    val total: Double,
    val payment: Double,
    val change: Double,
    val status: String = "PAID"
) {
    /**
     * Calculates total items quantity in this transaction.
     */
    fun getTotalItemCount(): Int {
        return items.sumOf { it.quantity }
    }
}
