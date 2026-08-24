package com.example.kasirku.data.repository

import com.example.kasirku.data.datasource.DummyDataSource
import com.example.kasirku.domain.model.Transaction
import com.example.kasirku.domain.repository.TransactionRepository

/**
 * Implementation of TransactionRepository storing transactions in-memory.
 */
class TransactionRepositoryImpl(
    private val dataSource: DummyDataSource = DummyDataSource
) : TransactionRepository {

    override fun getTransactions(): List<Transaction> {
        return dataSource.transactions.toList()
    }

    override fun getTransactionById(id: String): Transaction? {
        return dataSource.transactions.find { it.id == id }
    }

    override fun addTransaction(transaction: Transaction) {
        // Add new transaction at top of list
        dataSource.transactions.add(0, transaction)
    }

    override fun getTotalSalesToday(): Double {
        return dataSource.transactions.sumOf { it.total }
    }

    override fun getTotalTransactionsToday(): Int {
        return dataSource.transactions.size
    }

    override fun getTotalProductsSoldToday(): Int {
        return dataSource.transactions.sumOf { it.getTotalItemCount() }
    }
}
