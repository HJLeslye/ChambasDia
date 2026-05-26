package com.example.chambasdeldia.model

import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.Locale

data class Message(
    val emisor_id: String = "",
    val mensaje: String = "",
    val imageUrl: String? = null,
    val timestamp: Timestamp = Timestamp.now(),
    val leido: Boolean = false
) {
    // Esta función convierte el Timestamp de Firebase a texto "10:45 AM"
    fun getFormattedTime(): String {
        val date = timestamp.toDate()
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return sdf.format(date)
    }
}