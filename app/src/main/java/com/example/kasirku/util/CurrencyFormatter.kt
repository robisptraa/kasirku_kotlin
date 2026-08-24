package com.example.kasirku.util

import java.text.NumberFormat
import java.util.Locale

/**
 * Utility object for currency formatting according to Indonesian Rupiah standard.
 * Example: 25000.0 -> "Rp25.000"
 */
object CurrencyFormatter {
    fun formatRupiah(amount: Double): String {
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        numberFormat.maximumFractionDigits = 0
        numberFormat.minimumFractionDigits = 0
        var formatted = numberFormat.format(amount)
        // Clean up standard Java locale output spacing if needed e.g. "Rp 25.000" -> "Rp25.000"
        formatted = formatted.replace("Rp ", "Rp").replace("Rp", "Rp")
        return formatted
    }
}
