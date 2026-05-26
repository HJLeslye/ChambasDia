package com.example.chambasdeldia.viewmodel

import androidx.lifecycle.ViewModel
import com.example.chambasdeldia.model.ChatInfo
import com.example.chambasdeldia.model.Message
import com.google.firebase.firestore.FirebaseFirestore

class ChatViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()

    // Función para crear el chat y mandar el primer mensaje
    fun crearChatYEnviarMensaje(idChamba: String, miId: String, idOtroUsuario: String, textoMensaje: String) {

        // 1. Creamos el ID único combinando a los dos usuarios para no duplicar chats
        val idChatUnico = if (miId < idOtroUsuario) "${miId}_${idOtroUsuario}" else "${idOtroUsuario}_${miId}"

        // 2. Preparamos los datos generales del chat (Tu estructura principal)
        val infoDelChat = ChatInfo(
            id_chat = idChatUnico,
            id_post = idChamba,
            participantes = listOf(miId, idOtroUsuario)
        )

        // 3. Preparamos el mensaje
        val nuevoMensaje = Message(
            emisor_id = miId,
            mensaje = textoMensaje,
            leido = false
        )

        // 4. ¡AQUÍ SE CREA LA BASE DE DATOS!

        // Primero guardamos la info del chat en la colección "Chats"
        db.collection("Chats").document(idChatUnico).set(infoDelChat)
            .addOnSuccessListener {

                // Si fue exitoso, guardamos el mensaje en la subcolección "historial_mensajes"
                db.collection("Chats")
                    .document(idChatUnico)
                    .collection("historial_mensajes")
                    .add(nuevoMensaje)

            }
    }
}