package com.example.kasirku.data.datasource

import com.example.kasirku.domain.model.CartItem
import com.example.kasirku.domain.model.Category
import com.example.kasirku.domain.model.Product
import com.example.kasirku.domain.model.Transaction
import com.example.kasirku.util.DateFormatter

/**
 * In-Memory DataSource Singleton.
 * Holds initial dummy menu items and initial transactions.
 * Completely offline, zero database / remote API dependencies.
 */
object DummyDataSource {

    val products: List<Product> = listOf(
        // Food Items
        Product(
            id = 1,
            name = "Nasi Goreng Special",
            price = 25000.0,
            category = Category.FOOD,
            description = "Nasi goreng gurih dengan telur, ayam suwir, dan kerupuk renyah.",
            isAvailable = true
        ),
        Product(
            id = 2,
            name = "Mie Goreng",
            price = 22000.0,
            category = Category.FOOD,
            description = "Mie goreng khas café dengan bumbu rempah spesial.",
            isAvailable = true
        ),
        Product(
            id = 3,
            name = "Chicken Steak",
            price = 35000.0,
            category = Category.FOOD,
            description = "Dada ayam panggang disajikan dengan saus lada hitam dan kentang goreng.",
            isAvailable = true
        ),
        Product(
            id = 4,
            name = "Chicken Burger",
            price = 30000.0,
            category = Category.FOOD,
            description = "Burger ayam crispy dengan keju meleleh, selada segar, dan mayones.",
            isAvailable = true
        ),
        Product(
            id = 5,
            name = "Spaghetti Bolognese",
            price = 32000.0,
            category = Category.FOOD,
            description = "Pasta spaghetti dengan saus daging cincang sapi segar dan taburan keju.",
            isAvailable = true
        ),

        // Drink Items
        Product(
            id = 6,
            name = "Es Teh Manis",
            price = 8000.0,
            category = Category.DRINK,
            description = "Teh melati segar disajikan dingin dengan tingkat kemanisan pas.",
            isAvailable = true
        ),
        Product(
            id = 7,
            name = "Kopi Susu",
            price = 18000.0,
            category = Category.DRINK,
            description = "Kopi espresso pilihan dipadu dengan susu kental manis dan es.",
            isAvailable = true
        ),
        Product(
            id = 8,
            name = "Cappuccino",
            price = 22000.0,
            category = Category.DRINK,
            description = "Kopi cappuccino hangat/dingin dengan foam lembut di atasnya.",
            isAvailable = true
        ),
        Product(
            id = 9,
            name = "Lemon Tea",
            price = 12000.0,
            category = Category.DRINK,
            description = "Es teh segar dipadu dengan perasan buah lemon alami.",
            isAvailable = true
        ),
        Product(
            id = 10,
            name = "Air Mineral",
            price = 6000.0,
            category = Category.DRINK,
            description = "Air mineral kemasan 600ml dingin dan segar.",
            isAvailable = true
        )
    )

    // Pre-populated initial dummy transactions list stored in memory
    val transactions: MutableList<Transaction> = mutableListOf(
        Transaction(
            id = "TRX-20260824-001",
            date = DateFormatter.getCurrentFormattedDateTime(),
            cashierName = "Kasir Demo",
            items = listOf(
                CartItem(products[0], 2), // Nasi Goreng Special x 2 = 50.000
                CartItem(products[5], 1)  // Es Teh Manis x 1 = 8.000
            ),
            total = 58000.0,
            payment = 100000.0,
            change = 42000.0,
            status = "PAID"
        ),
        Transaction(
            id = "TRX-20260824-002",
            date = DateFormatter.getCurrentFormattedDateTime(),
            cashierName = "Kasir Demo",
            items = listOf(
                CartItem(products[2], 1), // Chicken Steak x 1 = 35.000
                CartItem(products[7], 1)  // Cappuccino x 1 = 22.000
            ),
            total = 57000.0,
            payment = 60000.0,
            change = 3000.0,
            status = "PAID"
        ),
        Transaction(
            id = "TRX-20260824-003",
            date = DateFormatter.getCurrentFormattedDateTime(),
            cashierName = "Kasir Demo",
            items = listOf(
                CartItem(products[3], 2), // Chicken Burger x 2 = 60.000
                CartItem(products[6], 2)  // Kopi Susu x 2 = 36.000
            ),
            total = 96000.0,
            payment = 100000.0,
            change = 4000.0,
            status = "PAID"
        )
    )
}
