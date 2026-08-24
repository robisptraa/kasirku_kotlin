package com.example.kasirku.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kasirku.data.repository.ProductRepositoryImpl
import com.example.kasirku.data.repository.TransactionRepositoryImpl
import com.example.kasirku.domain.model.CartItem
import com.example.kasirku.domain.model.Category
import com.example.kasirku.domain.model.Product
import com.example.kasirku.domain.model.Transaction
import com.example.kasirku.domain.repository.ProductRepository
import com.example.kasirku.domain.repository.TransactionRepository
import com.example.kasirku.domain.usecase.CalculateTotalUseCase
import com.example.kasirku.domain.usecase.CreateTransactionUseCase
import com.example.kasirku.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Main ViewModel for POS / Cart / Payment operations.
 * Uses StateFlow / MutableStateFlow and Kotlin Collection / Array constructs.
 */
class PosViewModel(
    private val productRepository: ProductRepository = ProductRepositoryImpl(),
    private val transactionRepository: TransactionRepository = TransactionRepositoryImpl()
) : ViewModel() {

    private val getProductsUseCase = GetProductsUseCase(productRepository)
    private val calculateTotalUseCase = CalculateTotalUseCase()
    private val createTransactionUseCase = CreateTransactionUseCase(transactionRepository, calculateTotalUseCase)

    // Array demonstration required by Exam rubric
    val quickPaymentAmounts: Array<Double> = arrayOf(50000.0, 100000.0, 150000.0)

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow(Category.ALL)
    val selectedCategory: StateFlow<Category> = _selectedCategory.asStateFlow()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _totalAmount = MutableStateFlow(0.0)
    val totalAmount: StateFlow<Double> = _totalAmount.asStateFlow()

    private val _paymentInput = MutableStateFlow("")
    val paymentInput: StateFlow<String> = _paymentInput.asStateFlow()

    private val _changeAmount = MutableStateFlow(0.0)
    val changeAmount: StateFlow<Double> = _changeAmount.asStateFlow()

    private val _paymentErrorMessage = MutableStateFlow<String?>(null)
    val paymentErrorMessage: StateFlow<String?> = _paymentErrorMessage.asStateFlow()

    private val _isPaymentDialogOpen = MutableStateFlow(false)
    val isPaymentDialogOpen: StateFlow<Boolean> = _isPaymentDialogOpen.asStateFlow()

    private val _lastTransaction = MutableStateFlow<Transaction?>(null)
    val lastTransaction: StateFlow<Transaction?> = _lastTransaction.asStateFlow()

    init {
        loadProducts()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        loadProducts()
    }

    fun onCategorySelect(category: Category) {
        _selectedCategory.value = category
        loadProducts()
    }

    private fun loadProducts() {
        _products.value = getProductsUseCase.execute(_searchQuery.value, _selectedCategory.value)
    }

    fun addToCart(product: Product) {
        val currentList = _cartItems.value.toMutableList()
        val existingIndex = currentList.indexOfFirst { it.product.id == product.id }

        if (existingIndex != -1) {
            val existingItem = currentList[existingIndex]
            currentList[existingIndex] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            currentList.add(CartItem(product, 1))
        }

        _cartItems.value = currentList
        recalculateTotal()
    }

    fun increaseQuantity(productId: Int) {
        val currentList = _cartItems.value.toMutableList()
        val index = currentList.indexOfFirst { it.product.id == productId }
        if (index != -1) {
            val item = currentList[index]
            currentList[index] = item.copy(quantity = item.quantity + 1)
            _cartItems.value = currentList
            recalculateTotal()
        }
    }

    fun decreaseQuantity(productId: Int) {
        val currentList = _cartItems.value.toMutableList()
        val index = currentList.indexOfFirst { it.product.id == productId }
        if (index != -1) {
            val item = currentList[index]
            if (item.quantity > 1) {
                currentList[index] = item.copy(quantity = item.quantity - 1)
            } else {
                currentList.removeAt(index)
            }
            _cartItems.value = currentList
            recalculateTotal()
        }
    }

    fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != productId }
        recalculateTotal()
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        recalculateTotal()
    }

    private fun recalculateTotal() {
        _totalAmount.value = calculateTotalUseCase.calculateTotal(_cartItems.value)
        calculateChange()
    }

    fun openPaymentDialog() {
        if (_cartItems.value.isEmpty()) return
        _paymentInput.value = ""
        _changeAmount.value = 0.0
        _paymentErrorMessage.value = null
        _isPaymentDialogOpen.value = true
    }

    fun closePaymentDialog() {
        _isPaymentDialogOpen.value = false
        _paymentErrorMessage.value = null
    }

    fun onPaymentInputChange(input: String) {
        // Strip non-digit characters
        val cleanInput = input.filter { it.isDigit() }
        _paymentInput.value = cleanInput
        calculateChange()
    }

    fun selectQuickPayment(amount: Double) {
        _paymentInput.value = amount.toLong().toString()
        calculateChange()
    }

    fun selectExactPayment() {
        _paymentInput.value = _totalAmount.value.toLong().toString()
        calculateChange()
    }

    private fun calculateChange() {
        val payment = _paymentInput.value.toDoubleOrNull() ?: 0.0
        val total = _totalAmount.value

        if (payment >= total) {
            _changeAmount.value = payment - total
            _paymentErrorMessage.value = null
        } else {
            _changeAmount.value = 0.0
            if (payment > 0) {
                val deficit = total - payment
                _paymentErrorMessage.value = "Nominal pembayaran kurang ${com.example.kasirku.util.CurrencyFormatter.formatRupiah(deficit)}"
            } else {
                _paymentErrorMessage.value = null
            }
        }
    }

    fun processPayment(): Result<Transaction> {
        val payment = _paymentInput.value.toDoubleOrNull() ?: 0.0
        val result = createTransactionUseCase.execute(
            items = _cartItems.value,
            payment = payment,
            cashierName = "Kasir Demo"
        )

        result.onSuccess { transaction ->
            _lastTransaction.value = transaction
            _isPaymentDialogOpen.value = false
            clearCart()
        }.onFailure { exception ->
            _paymentErrorMessage.value = exception.message ?: "Pembayaran gagal"
        }

        return result
    }
}
