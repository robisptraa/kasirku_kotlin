package com.example.kasirku.domain.repository

import com.example.kasirku.domain.model.Transaction

/**
 * Interface defining Transaction Repository Contract (Clean Architecture / Abstraction).
 */
interface TransactionRepository {
    fun getTransactions(): List<Transaction>
    fun getTransactionById(id: String): Transaction?
    fun addTransaction(transaction: Transaction)
    fun getTotalSalesToday(): Double
    fun getTotalTransactionsToday(): Int
    fun getTotalProductsSoldToday(): Int
}
