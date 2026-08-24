package com.example.kasirku.domain.usecase

import com.example.kasirku.domain.model.CartItem

/**
 * UseCase for POS calculations: subtotal, total, payment validation, and change calculation.
 * Demonstrates business logic separation required by exam rules.
 */
class CalculateTotalUseCase {

    fun calculateSubtotal(price: Double, quantity: Int): Double {
        return price * quantity
    }

    fun calculateTotal(cartItems: List<CartItem>): Double {
        return cartItems.sumOf { it.calculateSubtotal() }
    }

    fun calculateChange(total: Double, payment: Double): Double {
        return if (payment >= total) payment - total else 0.0
    }

    fun validatePayment(total: Double, payment: Double): Result<Double> {
        return if (payment >= total) {
            Result.success(payment - total)
        } else {
            val deficit = total - payment
            Result.failure(IllegalArgumentException(deficit.toString()))
        }
    }
}
