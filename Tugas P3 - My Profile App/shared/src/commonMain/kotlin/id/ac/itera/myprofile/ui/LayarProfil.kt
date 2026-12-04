package id.ac.itera.myprofile.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.myprofile.model.Profil
import id.ac.itera.myprofile.model.profilSaya

@Composable
fun LayarProfil(profil: Profil) {
    var tampilkanMinat by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F5F4))
            .verticalScroll(rememberScrollState())
    ) {
        ProfileHeader(profil.nama, "${profil.nim} | ${profil.prodi}", profil.inisial)

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ProfileCard("Tentang Saya") {
                Text(profil.bio, fontSize = 14.sp, lineHeight = 21.sp, color = Color(0xFF37474F))
            }

            ProfileCard("Informasi Kontak") {
                InfoItem(Icons.Default.Email, "Email", profil.email)
                HorizontalDivider(color = Color(0xFFECEFF1))
                InfoItem(Icons.Default.Phone, "Telepon", profil.telepon)
                HorizontalDivider(color = Color(0xFFECEFF1))
                InfoItem(Icons.Default.LocationOn, "Lokasi", profil.lokasi)
            }

            Button(
                onClick = { tampilkanMinat = !tampilkanMinat },
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text(if (tampilkanMinat) "Sembunyikan minat" else "Lihat minat dan keahlian")
                Spacer(Modifier.size(6.dp))
                Icon(
                    if (tampilkanMinat) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null
                )
            }

            AnimatedVisibility(
                visible = tampilkanMinat,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                ProfileCard("Minat dan Keahlian") {
                    BarisChip(profil.minat)
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewLayarProfil() {
    MaterialTheme { LayarProfil(profilSaya) }
}
