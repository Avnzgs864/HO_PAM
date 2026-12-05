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
import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.GEMINI_BASE_URL
import com.itera.pam.p10.GEMINI_MODEL
import com.itera.pam.p10.bacaKunciGemini
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class GeminiPart(val text: String)

@Serializable
data class GeminiContent(val parts: List<GeminiPart>)

@Serializable
data class GeminiRequest(val contents: List<GeminiContent>)

@Serializable
data class GeminiCandidate(val content: GeminiContent? = null)

@Serializable
data class GeminiResponse(val candidates: List<GeminiCandidate>? = null)

class RealAiRepository(
    private val kunci: String,
    private val client: HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
        install(HttpTimeout) { requestTimeoutMillis = 30_000 }
        expectSuccess = true
    }
) : AiRepository {

    override suspend fun ask(prompt: String): Result<String> = try {
        val requestBody = GeminiRequest(contents = listOf(GeminiContent(listOf(GeminiPart(prompt)))))
        val response = client.post("$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent") {
            header("x-goog-api-key", kunci)
            contentType(ContentType.Application.Json)
            setBody(requestBody)
        }
        val geminiResponse = response.body<GeminiResponse>()
        val text = geminiResponse.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
        if (text == null) Result.failure(Exception("Tidak ada jawaban dari Gemini (mungkin kena safety filter)"))
        else Result.success(text.trim())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}

@Composable
fun Handson1Screen() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform? Jawab singkat.") }
    var result by remember { mutableStateOf("(belum ada jawaban)") }
    var memuat by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val kunci = remember { bacaKunciGemini() }
    val repository = remember { RealAiRepository(kunci) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Panggil Gemini API")
        Text(if (kunci.isBlank()) "Kunci belum diisi di local.properties, jadi panggilan akan gagal." else "Model: $GEMINI_MODEL")
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pertanyaan") })
        Button(enabled = !memuat, onClick = {
            scope.launch {
                memuat = true
                result = repository.ask(input).fold(
                    onSuccess = { it },
                    onFailure = { "Error: ${it.message}" }
                )
                memuat = false
            }
        }) {
            Text(if (memuat) "Menunggu jawaban" else "Tanya AI (Real)")
        }
        Text(result)
    }
}
