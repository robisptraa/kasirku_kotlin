package com.example.kasirku.domain.usecase

import com.example.kasirku.domain.model.Transaction
import com.example.kasirku.domain.repository.TransactionRepository

/**
 * UseCase for retrieving transaction history & single transaction detail.
 */
class GetTransactionsUseCase(
    private val repository: TransactionRepository
) {
    fun getAll(): List<Transaction> {
        return repository.getTransactions()
    }

    fun getById(id: String): Transaction? {
        return repository.getTransactionById(id)
    }

    fun search(query: String): List<Transaction> {
        if (query.isBlank()) return repository.getTransactions()
        return repository.getTransactions().filter { transaction ->
            transaction.id.contains(query, ignoreCase = true) ||
            transaction.cashierName.contains(query, ignoreCase = true)
        }
    }
}
