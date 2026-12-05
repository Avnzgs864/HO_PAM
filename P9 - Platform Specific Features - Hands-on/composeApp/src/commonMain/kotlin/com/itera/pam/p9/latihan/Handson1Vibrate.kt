package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.vibrate

@Composable
fun Handson1Screen() {
    var jumlah by remember { mutableIntStateOf(0) }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")
        Text("Platform: ${getPlatformName()}")
        Button(onClick = {
            vibrate()
            jumlah++
        }) {
            Text("Getar!")
        }
        Text("vibrate() sudah dipanggil $jumlah kali")
        Text("Android dan iOS bergetar sungguhan, desktop hanya mencetak log ke console karena tidak punya motor getar.")
    }
}
