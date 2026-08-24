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
 * ViewModel managing Transaction Detail / Digital Receipt view state.
 */
class DetailViewModel(
    private val transactionRepository: TransactionRepository = TransactionRepositoryImpl()
) : ViewModel() {

    private val getTransactionsUseCase = GetTransactionsUseCase(transactionRepository)

    private val _transaction = MutableStateFlow<Transaction?>(null)
    val transaction: StateFlow<Transaction?> = _transaction.asStateFlow()

    fun loadTransaction(transactionId: String) {
        _transaction.value = getTransactionsUseCase.getById(transactionId)
    }
}
