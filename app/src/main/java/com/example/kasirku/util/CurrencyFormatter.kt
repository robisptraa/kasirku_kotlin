package com.example.kasirku.util

import java.text.NumberFormat
import java.util.Locale


object CurrencyFormatter {
    fun formatRupiah(amount: Double): String {
        val localeID = Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        numberFormat.maximumFractionDigits = 0
        numberFormat.minimumFractionDigits = 0
        var formatted = numberFormat.format(amount)
        formatted = formatted.replace("Rp ", "Rp").replace("Rp", "Rp")
        return formatted
    }
}
