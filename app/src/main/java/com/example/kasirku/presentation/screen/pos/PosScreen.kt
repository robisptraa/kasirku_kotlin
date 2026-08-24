package com.example.kasirku.presentation.screen.pos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.kasirku.domain.model.Category
import com.example.kasirku.presentation.component.AppTopBar
import com.example.kasirku.presentation.component.CartItemCard
import com.example.kasirku.presentation.component.CategoryChip
import com.example.kasirku.presentation.component.EmptyState
import com.example.kasirku.presentation.component.PrimaryButton
import com.example.kasirku.presentation.component.ProductCard
import com.example.kasirku.presentation.screen.payment.PaymentDialog
import com.example.kasirku.presentation.viewmodel.PosViewModel
import com.example.kasirku.util.CurrencyFormatter

@Composable
fun PosScreen(
    viewModel: PosViewModel,
    onNavigateBack: () -> Unit,
    onTransactionSuccess: (String) -> Unit
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val products by viewModel.products.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()
    val totalAmount by viewModel.totalAmount.collectAsState()
    val paymentInput by viewModel.paymentInput.collectAsState()
    val changeAmount by viewModel.changeAmount.collectAsState()
    val paymentError by viewModel.paymentErrorMessage.collectAsState()
    val isPaymentDialogOpen by viewModel.isPaymentDialogOpen.collectAsState()

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Transaksi Baru (POS)",
                canNavigateBack = true,
                onNavigateBack = onNavigateBack
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Main POS Content Area (Top: Product Picker, Bottom/Cart: Order Panel)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.onSearchQueryChange(it) },
                    placeholder = { Text("Cari produk...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Cari"
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Category Tabs
                Row(modifier = Modifier.fillMaxWidth()) {
                    Category.values().forEach { category ->
                        CategoryChip(
                            category = category,
                            isSelected = selectedCategory == category,
                            onSelected = { viewModel.onCategorySelect(it) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Products Picker List
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    items(products) { product ->
                        ProductCard(
                            product = product,
                            onAddToCart = { viewModel.addToCart(it) }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }

            // Bottom Cart / Summary Panel
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.ShoppingCart,
                                contentDescription = "Keranjang",
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = " Keranjang (${cartItems.sumOf { it.quantity }})",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        if (cartItems.isNotEmpty()) {
                            IconButton(onClick = { viewModel.clearCart() }) {
                                Icon(
                                    imageVector = Icons.Filled.Delete,
                                    contentDescription = "Bersihkan Keranjang",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    if (cartItems.isEmpty()) {
                        EmptyState(
                            title = "Keranjang Masih Kosong",
                            subtitle = "Pilih produk di atas untuk menambahkan ke keranjang.",
                            modifier = Modifier.height(100.dp)
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                        ) {
                            items(cartItems) { item ->
                                CartItemCard(
                                    cartItem = item,
                                    onIncrease = { viewModel.increaseQuantity(it) },
                                    onDecrease = { viewModel.decreaseQuantity(it) },
                                    onRemove = { viewModel.removeFromCart(it) }
                                )
                            }
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Total Pembayaran:",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = CurrencyFormatter.formatRupiah(totalAmount),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        PrimaryButton(
                            text = "Bayar sekarang",
                            onClick = { viewModel.openPaymentDialog() },
                            enabled = cartItems.isNotEmpty()
                        )
                    }
                }
            }
        }
    }

    // Payment Dialog Component Trigger
    if (isPaymentDialogOpen) {
        PaymentDialog(
            totalAmount = totalAmount,
            paymentInput = paymentInput,
            quickPaymentAmounts = viewModel.quickPaymentAmounts,
            changeAmount = changeAmount,
            paymentError = paymentError,
            onPaymentInputChange = { viewModel.onPaymentInputChange(it) },
            onQuickPaymentSelect = { viewModel.selectQuickPayment(it) },
            onExactPaymentSelect = { viewModel.selectExactPayment() },
            onDismiss = { viewModel.closePaymentDialog() },
            onConfirmPayment = {
                val result = viewModel.processPayment()
                result.onSuccess { transaction ->
                    onTransactionSuccess(transaction.id)
                }
            }
        )
    }
}
