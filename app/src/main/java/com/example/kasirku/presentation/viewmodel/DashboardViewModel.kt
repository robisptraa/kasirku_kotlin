package com.example.kasirku.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kasirku.data.repository.TransactionRepositoryImpl
import com.example.kasirku.domain.model.Transaction
import com.example.kasirku.domain.repository.TransactionRepository
import com.example.kasirku.util.DateFormatter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel managing Dashboard metrics state.
 */
class DashboardViewModel(
    private val transactionRepository: TransactionRepository = TransactionRepositoryImpl()
) : ViewModel() {

    private val _totalSales = MutableStateFlow(0.0)
    val totalSales: StateFlow<Double> = _totalSales.asStateFlow()

    private val _totalTransactions = MutableStateFlow(0)
    val totalTransactions: StateFlow<Int> = _totalTransactions.asStateFlow()

    private val _productsSold = MutableStateFlow(0)
    val productsSold: StateFlow<Int> = _productsSold.asStateFlow()

    private val _ordersToday = MutableStateFlow(0)
    val ordersToday: StateFlow<Int> = _ordersToday.asStateFlow()

    private val _recentTransactions = MutableStateFlow<List<Transaction>>(emptyList())
    val recentTransactions: StateFlow<List<Transaction>> = _recentTransactions.asStateFlow()

    private val _currentDate = MutableStateFlow("")
    val currentDate: StateFlow<String> = _currentDate.asStateFlow()

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        _totalSales.value = transactionRepository.getTotalSalesToday()
        _totalTransactions.value = transactionRepository.getTotalTransactionsToday()
        _productsSold.value = transactionRepository.getTotalProductsSoldToday()
        _ordersToday.value = transactionRepository.getTotalTransactionsToday()
        _recentTransactions.value = transactionRepository.getTransactions().take(5)
        _currentDate.value = DateFormatter.getCurrentFormattedDate()
    }
}
