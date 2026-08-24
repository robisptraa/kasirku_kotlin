package com.example.kasirku.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Utility object for formatting dates across the application.
 */
object DateFormatter {
    
    fun getCurrentFormattedDate(): String {
        val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID"))
        return dateFormat.format(Date())
    }

    fun getCurrentFormattedDateTime(): String {
        val dateFormat = SimpleDateFormat("dd MMMM yyyy • HH:mm", Locale("id", "ID"))
        return dateFormat.format(Date())
    }

    fun generateTransactionCode(): String {
        val dateFormat = SimpleDateFormat("yyyyMMdd", Locale.getDefault())
        val dateStr = dateFormat.format(Date())
        val randomNum = (100..999).random()
        return "TRX-$dateStr-$randomNum"
    }
}
