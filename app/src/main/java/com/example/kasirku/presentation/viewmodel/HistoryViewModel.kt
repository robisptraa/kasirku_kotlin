package com.example.kasirku.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kasirku.data.repository.TransactionRepositoryImpl
import com.example.kasirku.domain.model.Transaction
import com.example.kasirku.domain.repository.TransactionRepository
import com.example.kasirku.domain.usecase.GetTransactionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel managing Transaction History list state and search filtering.
 */
class HistoryViewModel(
    private val transactionRepository: TransactionRepository = TransactionRepositoryImpl()
) : ViewModel() {

    private val getTransactionsUseCase = GetTransactionsUseCase(transactionRepository)

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()

    init {
        loadTransactions()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        loadTransactions()
    }

    fun loadTransactions() {
        _transactions.value = getTransactionsUseCase.search(_searchQuery.value)
    }
}
