package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission
import com.itera.pam.p9.rememberMintaIzinKamera

@Composable
fun Handson2Screen() {
    var diizinkan by remember { mutableStateOf(hasCameraPermission()) }
    val mintaIzin = rememberMintaIzinKamera { diizinkan = it }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text("Status izin kamera: ${if (diizinkan) "DIBERIKAN" else "BELUM DIBERIKAN"}")
        Text(
            if (diizinkan) "Kamera siap dipakai untuk mengambil foto."
            else "Fitur foto dimatikan dulu sampai izin kamera diberikan."
        )
        Button(onClick = mintaIzin) {
            Text("Minta Izin Kamera")
        }
        Button(onClick = { diizinkan = hasCameraPermission() }) {
            Text("Periksa Ulang")
        }
    }
}
