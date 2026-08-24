package com.example.kasirku.domain.usecase

import com.example.kasirku.domain.model.CartItem
import com.example.kasirku.domain.model.Transaction
import com.example.kasirku.domain.repository.TransactionRepository
import com.example.kasirku.util.DateFormatter

/**
 * UseCase to generate transaction ID, create Transaction object, and store in repository.
 */
class CreateTransactionUseCase(
    private val transactionRepository: TransactionRepository,
    private val calculateTotalUseCase: CalculateTotalUseCase = CalculateTotalUseCase()
) {
    fun execute(
        items: List<CartItem>,
        payment: Double,
        cashierName: String = "Kasir Demo"
    ): Result<Transaction> {
        if (items.isEmpty()) {
            return Result.failure(IllegalStateException("Keranjang masih kosong"))
        }

        val total = calculateTotalUseCase.calculateTotal(items)
        val validationResult = calculateTotalUseCase.validatePayment(total, payment)

        if (validationResult.isFailure) {
            val deficit = total - payment
            return Result.failure(IllegalArgumentException("Nominal pembayaran tidak mencukupi (kurang Rp$deficit)"))
        }

        val change = validationResult.getOrDefault(0.0)
        val transactionId = DateFormatter.generateTransactionCode()
        val formattedDate = DateFormatter.getCurrentFormattedDateTime()

        val newTransaction = Transaction(
            id = transactionId,
            date = formattedDate,
            cashierName = cashierName,
            items = items.toList(),
            total = total,
            payment = payment,
            change = change,
            status = "PAID"
        )

        transactionRepository.addTransaction(newTransaction)
        return Result.success(newTransaction)
    }
}
