package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3Screen(holder: UserListStateHolder = remember { UserListStateHolder() }) {
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) { holder.load() }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Hands-on 3: Loading/Error UI")
        when (val s = state) {
            UiState.Loading -> {
                CircularProgressIndicator()
                Text("Memuat daftar user")
            }
            is UiState.Success -> {
                Text("${s.users.size} user dari server")
                LazyColumn(modifier = Modifier.heightIn(max = 600.dp)) {
                    items(s.users, key = { it.id }) { user ->
                        Column(modifier = Modifier.padding(vertical = 6.dp)) {
                            Text(user.name, style = MaterialTheme.typography.titleMedium)
                            Text(user.email, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
            is UiState.Error -> {
                Text(s.message, color = MaterialTheme.colorScheme.error)
                Button(onClick = { scope.launch { holder.load() } }) { Text("Coba Lagi") }
            }
        }
    }
}
