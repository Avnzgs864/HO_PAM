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
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.myprofile.model.Profil
import id.ac.itera.myprofile.model.profilSaya

@Composable
fun LayarProfil(
    profil: Profil,
    tampilkanMinat: Boolean,
    modeGelap: Boolean,
    onGantiMinat: () -> Unit,
    onGantiModeGelap: () -> Unit,
    onEdit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        ProfileHeader(profil.nama, "${profil.nim} | ${profil.prodi}", profil.inisial)

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ProfileCard("Tentang Saya") {
                Text(profil.bio, fontSize = 14.sp, lineHeight = 21.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            ProfileCard("Informasi Kontak") {
                InfoItem(Icons.Default.Email, "Email", profil.email)
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                InfoItem(Icons.Default.Phone, "Telepon", profil.telepon)
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                InfoItem(Icons.Default.LocationOn, "Lokasi", profil.lokasi)
            }

            ProfileCard("Tampilan") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Mode gelap", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                        Text(
                            if (modeGelap) "Aktif, warna gelap dipakai" else "Nonaktif, warna terang dipakai",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = modeGelap, onCheckedChange = { onGantiModeGelap() })
                }
            }

            OutlinedButton(onClick = onEdit, modifier = Modifier.fillMaxWidth().height(48.dp)) {
                Icon(Icons.Default.Edit, contentDescription = null)
                Spacer(Modifier.size(8.dp))
                Text("Edit profil")
            }

            Button(
                onClick = onGantiMinat,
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
    MaterialTheme { LayarProfil(profilSaya, tampilkanMinat = false, modeGelap = false, {}, {}, {}) }
}
