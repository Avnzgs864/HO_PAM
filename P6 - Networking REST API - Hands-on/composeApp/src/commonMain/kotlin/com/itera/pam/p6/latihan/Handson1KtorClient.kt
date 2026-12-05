package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

const val USERS_URL = "https://jsonplaceholder.typicode.com/users"

@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

val client: HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
    expectSuccess = true
}

suspend fun fetchUsers(): List<RemoteUser> = client.get(USERS_URL).body()

@Composable
fun Handson1Screen() {
    var hasil by remember { mutableStateOf("Mengambil data dari $USERS_URL") }
    LaunchedEffect(Unit) {
        hasil = try {
            val users = fetchUsers()
            "Berhasil mengambil ${users.size} user\n" + users.take(3).joinToString("\n") { "${it.id}. ${it.name} (${it.email})" }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            "Gagal: ${pesanUntuk(e)}"
        }
    }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Ktor Client Dasar & GET Request")
        Text(hasil, modifier = Modifier.padding(top = 8.dp))
    }
}
