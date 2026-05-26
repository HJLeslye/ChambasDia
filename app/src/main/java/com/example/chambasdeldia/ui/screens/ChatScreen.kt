package com.example.chambasdeldia.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chambasdeldia.model.Message

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(messages: List<Message>, onSendMessage: (String) -> Unit) {
    var textState by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Juan Pérez", color = Color(0xFFC5E1A5), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFFFBC02D), modifier = Modifier.size(16.dp))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Build, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Instalación Eléctrica", color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar", tint = Color(0xFFC5E1A5))
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Info, contentDescription = "Info", tint = Color(0xFFC5E1A5))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF121212))
            )
        },
        bottomBar = {
            ChatInputBar(
                textValue = textState,
                onValueChange = { textState = it },
                onSend = {
                    onSendMessage(textState)
                    textState = ""
                }
            )
        },
        containerColor = Color(0xFF121212)
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            reverseLayout = false
        ) {
            item {
                Box(Modifier.fillMaxWidth().padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
                    Text("HOY", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.background(Color(0xFF1E1E1E), CircleShape).padding(horizontal = 12.dp, vertical = 4.dp))
                }
            }
            items(messages) { message ->
                ChatBubble(message)
            }
        }
    }
}

@Composable
fun ChatBubble(message: Message) {
    // Actualizado al nuevo nombre de la variable (emisor_id)
    val isMe = message.emisor_id == "my_user_id"
    val alignment = if (isMe) Alignment.End else Alignment.Start
    val bubbleColor = if (isMe) Color(0xFF2E7D32) else Color(0xFF212121)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = alignment
    ) {
        Surface(
            color = bubbleColor,
            shape = RoundedCornerShape(
                topStart = 12.dp, topEnd = 12.dp,
                bottomStart = if (isMe) 12.dp else 0.dp,
                bottomEnd = if (isMe) 0.dp else 12.dp
            )
        ) {
            Text(
                // Actualizado al nuevo nombre de la variable (mensaje)
                text = message.mensaje,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                color = Color.White,
                fontSize = 15.sp
            )
        }
        Text(
            // La función ya existe en tu Message.kt
            text = message.getFormattedTime(),
            color = Color.Gray,
            fontSize = 10.sp,
            modifier = Modifier.padding(top = 2.dp, start = 4.dp, end = 4.dp)
        )
    }
}

@Composable
fun ChatInputBar(textValue: String, onValueChange: (String) -> Unit, onSend: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF121212))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.PhotoCamera, contentDescription = "Cámara", tint = Color.Gray, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.width(12.dp))
        TextField(
            value = textValue,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text("Escribe un mensaje...", color = Color.Gray, fontSize = 14.sp) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF1E1E1E),
                unfocusedContainerColor = Color(0xFF1E1E1E),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            shape = RoundedCornerShape(28.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        FloatingActionButton(
            onClick = onSend,
            containerColor = Color(0xFFFBC02D),
            shape = CircleShape,
            modifier = Modifier.size(48.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Enviar", tint = Color.Black, modifier = Modifier.size(20.dp))
        }
    }
}

@Preview(showBackground = true, name = "Vista Previa Chambas")
@Composable
fun ChatPreview() {
    // Ya no usamos isMe = false aquí, el ChatBubble lo calcula solo con el emisor_id
    val demoMessages = listOf(
        Message(emisor_id = "other", mensaje = "Hola Juan, vi tu postulación. ¿Tienes disponibilidad para empezar el lunes?"),
        Message(emisor_id = "my_user_id", mensaje = "Qué tal, sí. Tengo el equipo listo. ¿En qué zona de Salvatierra sería?")
    )
    MaterialTheme {
        ChatScreen(messages = demoMessages, onSendMessage = {})
    }
}