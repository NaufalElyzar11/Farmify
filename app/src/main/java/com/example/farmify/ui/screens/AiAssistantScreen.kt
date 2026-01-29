package com.example.farmify.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.farmify.R // Pastikan Anda punya gambar avatar di res/drawable
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

// Data class untuk setiap pesan
data class Message(
    val text: String,
    val author: String,
    val timestamp: String
)

const val USER_AUTHOR = "user"
const val ASSISTANT_AUTHOR = "assistant"

@Composable
fun AiAssistantScreen(navController: NavController) {
    // State untuk fungsionalitas dummy
    val messages = remember {
        mutableStateListOf(
            Message("Hello, how are you doing?", USER_AUTHOR, "08:15 AM"),
            Message("I'm doing well, thank you! How can I help you today?", ASSISTANT_AUTHOR, "08:16 AM")
        )
    }
    var textInput by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var isAssistantTyping by remember { mutableStateOf(false) }


    // Fungsi untuk mengirim pesan
    val onSendMessage: (String) -> Unit = { text ->
        if (text.isNotBlank()) {
            val currentTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            messages.add(Message(text, USER_AUTHOR, currentTime))
            textInput = ""
            isAssistantTyping = true

            // Scroll ke pesan terbaru
            coroutineScope.launch {
                listState.animateScrollToItem(messages.size - 1)
            }

            // Dummy response dari assistant
            coroutineScope.launch {
                delay(2000) // Jeda 2 detik untuk simulasi mengetik
                val assistantTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
                messages.add(
                    Message(
                        "Maaf, saya adalah asisten virtual dalam tahap pengembangan. Untuk saat ini, coba tanyakan tentang 'cara menanam bayam' atau 'nutrisi untuk tomat'.",
                        ASSISTANT_AUTHOR,
                        assistantTime
                    )
                )
                isAssistantTyping = false
                // Scroll lagi setelah mendapat balasan
                listState.animateScrollToItem(messages.size - 1)
            }
        }
    }

    Scaffold(
        topBar = { AiAssistantHeader(navController = navController) },
        bottomBar = {
            ChatInputBar(
                text = textInput,
                onTextChanged = { textInput = it },
                onSendClicked = { onSendMessage(textInput) }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(messages) { message ->
                if (message.author == USER_AUTHOR) {
                    UserMessageBubble(message = message)
                } else {
                    AssistantMessageBubble(message = message)
                }
            }
            if (isAssistantTyping) {
                item {
                    TypingIndicator()
                }
            }
        }
    }
}

@Composable
fun UserMessageBubble(message: Message) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Column(horizontalAlignment = Alignment.End) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp, 16.dp, 4.dp, 16.dp))
                    .background(Color(0xFFE8F5E9)) // Hijau sangat muda
                    .padding(12.dp)
            ) {
                Text(text = message.text, color = Color.DarkGray)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = message.timestamp, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun AssistantMessageBubble(message: Message) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        // Ganti dengan gambar avatar Anda
        Image(
            painter = painterResource(id = R.drawable.assistant_avatar), // Ganti dengan ID avatar Anda
            contentDescription = "Assistant Avatar",
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(50))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(horizontalAlignment = Alignment.Start) {
            Text("Assistant", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp))
                    .background(Color(0xFF4CAF50)) // Hijau
                    .padding(12.dp)
            ) {
                Text(text = message.text, color = Color.White)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = message.timestamp, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun TypingIndicator() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        Image(
            painter = painterResource(id = R.drawable.assistant_avatar),
            contentDescription = "Assistant Avatar",
            modifier = Modifier.size(40.dp).clip(RoundedCornerShape(50))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(horizontalAlignment = Alignment.Start) {
            Text("Assistant", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp))
                    .background(Color(0xFF4CAF50))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                // Dummy typing dots
                Text("...", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun ChatInputBar(
    text: String,
    onTextChanged: (String) -> Unit,
    onSendClicked: () -> Unit
) {
    Surface(shadowElevation = 8.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = onTextChanged,
                placeholder = { Text("Type a question...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    // === PERBAIKAN DI SINI ===
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    focusedContainerColor = Color(0xFFF0F0F0),
                    unfocusedContainerColor = Color(0xFFF0F0F0)
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
                onClick = onSendClicked,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFF4CAF50)),
                enabled = text.isNotBlank()
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun AiAssistantHeader(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
            .background(Color(0xFFC8E6C9))
            .padding(horizontal = 16.dp, vertical = 20.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.Black)
            }
            Text(
                text = "AI Assistant",
                color = Color.Black,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}