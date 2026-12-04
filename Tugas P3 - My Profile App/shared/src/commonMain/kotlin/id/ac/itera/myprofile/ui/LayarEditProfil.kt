package id.ac.itera.myprofile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun KolomProfil(
    label: String,
    nilai: String,
    onNilaiBerubah: (String) -> Unit,
    galat: String? = null,
    satuBaris: Boolean = true,
    jenisKeyboard: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onNilaiBerubah,
        label = { Text(label) },
        isError = galat != null,
        supportingText = galat?.let { { Text(it) } },
        singleLine = satuBaris,
        minLines = if (satuBaris) 1 else 3,
        keyboardOptions = KeyboardOptions(keyboardType = jenisKeyboard),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun LayarEditProfil(
    state: ProfileUiState,
    onNamaBerubah: (String) -> Unit,
    onBioBerubah: (String) -> Unit,
    onEmailBerubah: (String) -> Unit,
    onTeleponBerubah: (String) -> Unit,
    onLokasiBerubah: (String) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    val draft = state.draft
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Edit Profil", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)

        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            FotoProfil(draft.inisial, ukuran = 80)
            Text(
                draft.nama.ifBlank { "Nama belum diisi" },
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        ProfileCard("Data diri") {
            KolomProfil("Nama", draft.nama, onNamaBerubah, state.galatNama)
            KolomProfil("Bio", draft.bio, onBioBerubah, satuBaris = false)
        }

        ProfileCard("Kontak") {
            KolomProfil("Email", draft.email, onEmailBerubah, state.galatEmail, jenisKeyboard = KeyboardType.Email)
            KolomProfil("Telepon", draft.telepon, onTeleponBerubah, jenisKeyboard = KeyboardType.Phone)
            KolomProfil("Lokasi", draft.lokasi, onLokasiBerubah)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onBatal, modifier = Modifier.weight(1f).height(48.dp)) {
                Text("Batal")
            }
            Button(onClick = onSimpan, enabled = state.bisaSimpan, modifier = Modifier.weight(1f).height(48.dp)) {
                Text("Simpan")
            }
        }
    }
}

@Preview
@Composable
fun PreviewLayarEditProfil() {
    MaterialTheme {
        LayarEditProfil(ProfileUiState(sedangEdit = true), {}, {}, {}, {}, {}, {}, {})
    }
}
