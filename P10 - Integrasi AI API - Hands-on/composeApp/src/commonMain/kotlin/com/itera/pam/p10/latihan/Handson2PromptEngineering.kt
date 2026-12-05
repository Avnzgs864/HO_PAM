package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.pilihRepository
import kotlinx.coroutines.launch

const val SYSTEM_INSTRUCTION =
    "Kamu adalah asisten belajar mahasiswa ITERA. Jawab dalam Bahasa Indonesia yang santai tapi sopan, maksimal 2 kalimat, tanpa markdown."

fun buildPrompt(userInput: String): String = "$SYSTEM_INSTRUCTION\n\nPertanyaan: ${userInput.trim()}"

@Composable
fun Handson2Screen() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform?") }
    var promptPreview by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val repository = remember { pilihRepository() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Prompt Engineering")
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pertanyaan") })
        Button(onClick = {
            promptPreview = buildPrompt(input)
            answer = "(menunggu jawaban)"
            scope.launch {
                answer = repository.ask(promptPreview).getOrElse { "Error: ${it.message}" }
            }
        }) {
            Text("Kirim (dengan System Instruction)")
        }

        Text("Prompt yang dikirim ke AI:")
        Text(promptPreview.ifBlank { "(belum dikirim)" })
        Text("Jawaban AI:")
        Text(answer.ifBlank { "(belum ada jawaban)" })
    }
}
