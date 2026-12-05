package com.itera.pam.p10.latihan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.pilihRepository
import kotlinx.coroutines.launch

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3Screen() {
    var messages by remember { mutableStateOf(listOf<ChatMessage>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { pilihRepository() }
    val daftar = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) daftar.animateScrollToItem(messages.lastIndex)
    }

    Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Hands-on 3: AI-Powered Chat")
        LazyColumn(
            state = daftar,
            modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp, max = 460.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(messages) { pesan -> Gelembung(pesan) }
        }
        if (isLoading) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(Modifier.size(20.dp))
                Text("AI sedang mengetik", modifier = Modifier.padding(start = 8.dp))
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Tulis pesan") },
                modifier = Modifier.weight(1f)
            )
            Button(
                enabled = input.isNotBlank() && !isLoading,
                onClick = {
                    val pertanyaan = input.trim()
                    messages = messages + ChatMessage(isUser = true, text = pertanyaan)
                    input = ""
                    isLoading = true
                    scope.launch {
                        val hasil = repository.ask(buildPrompt(pertanyaan)).getOrElse { "Maaf, AI gagal menjawab: ${it.message}" }
                        messages = messages + ChatMessage(isUser = false, text = hasil)
                        isLoading = false
                    }
                }
            ) { Text("Kirim") }
        }
    }
}

@Composable
private fun Gelembung(pesan: ChatMessage) {
    Box(Modifier.fillMaxWidth(), contentAlignment = if (pesan.isUser) Alignment.CenterEnd else Alignment.CenterStart) {
        Text(
            pesan.text,
            color = if (pesan.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .widthIn(max = 300.dp)
                .background(
                    if (pesan.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    RoundedCornerShape(14.dp)
                )
                .padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}
