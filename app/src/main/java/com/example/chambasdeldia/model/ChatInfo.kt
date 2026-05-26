package com.example.chambasdeldia.model

data class ChatInfo(
    val id_chat: String = "",
    val id_post: String = "", // El ID de la chamba (ej: instalación eléctrica)
    val participantes: List<String> = emptyList() // Lista con el ID del trabajador y empleador
)