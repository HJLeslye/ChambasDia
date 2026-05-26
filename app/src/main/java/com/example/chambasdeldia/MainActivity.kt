package com.example.chambasdeldia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chambasdeldia.model.Message
import com.example.chambasdeldia.ui.screens.ChatScreen
import com.example.chambasdeldia.viewmodel.ChatViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 1. Llamamos a tu experto en bases de datos (ViewModel)
                    val chatViewModel: ChatViewModel = viewModel()

                    // 2. Mensajes de prueba para que no se vea vacío el emulador
                    val mensajesDePrueba = listOf(
                        Message(emisor_id = "other", mensaje = "Hola Juan, vi tu postulación. ¿Tienes disponibilidad para empezar el lunes?"),
                        Message(emisor_id = "my_user_id", mensaje = "Qué tal, sí. Tengo el equipo listo. ¿En qué zona de Salvatierra sería?")
                    )

                    // 3. Mostramos tu pantalla y conectamos el botón de enviar
                    ChatScreen(
                        messages = mensajesDePrueba,
                        onSendMessage = { textoEscrito ->
                            // Cuando el usuario presione el botón amarillo, esto va a Firebase
                            chatViewModel.crearChatYEnviarMensaje(
                                idChamba = "chamba_instalacion_123",
                                miId = "my_user_id",
                                idOtroUsuario = "juan_perez",
                                textoMensaje = textoEscrito
                            )
                        }
                    )
                }
            }
        }
    }
}