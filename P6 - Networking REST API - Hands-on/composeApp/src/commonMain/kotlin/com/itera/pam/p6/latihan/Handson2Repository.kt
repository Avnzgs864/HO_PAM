package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserRepository(
    private val ambil: suspend () -> List<RemoteUser> = ::fetchUsers
) {
    suspend fun getUsers(): List<RemoteUser> = ambil()
}

sealed interface UiState {
    data object Loading : UiState
    data class Success(val users: List<RemoteUser>) : UiState
    data class Error(val message: String) : UiState
}

fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException -> "Server lama merespons. Coba lagi."
    is ClientRequestException ->
        if (e.response.status.value == 404) "Data tidak ditemukan." else "Permintaan ditolak server."
    is ServerResponseException -> "Server sedang bermasalah. Coba beberapa saat lagi."
    else -> "Tidak bisa terhubung. Periksa internet."
}

class UserListStateHolder(
    private val repository: UserRepository = UserRepository()
) {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    suspend fun load() {
        _state.value = UiState.Loading
        _state.value = try {
            UiState.Success(repository.getUsers())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            UiState.Error(pesanUntuk(e))
        }
    }
}

@Composable
fun Handson2Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Repository Pattern & Loading State")
        Text("UserListStateHolder.load() mengubah state Loading lalu Success atau Error, hasilnya ditampilkan di Latihan 3.")
    }
}
