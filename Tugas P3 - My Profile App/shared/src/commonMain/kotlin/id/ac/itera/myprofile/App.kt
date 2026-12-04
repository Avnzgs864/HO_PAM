package id.ac.itera.myprofile

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.myprofile.ui.LayarEditProfil
import id.ac.itera.myprofile.ui.LayarProfil
import id.ac.itera.myprofile.ui.ProfileViewModel

private val WarnaTerang = lightColorScheme(
    primary = Color(0xFF00796B),
    onPrimary = Color.White,
    secondary = Color(0xFF1565C0),
    background = Color(0xFFF2F5F4),
    onBackground = Color(0xFF1B1F1E),
    surface = Color.White,
    onSurface = Color(0xFF1B1F1E),
    onSurfaceVariant = Color(0xFF546E7A),
    outlineVariant = Color(0xFFCFD8DC)
)

private val WarnaGelap = darkColorScheme(
    primary = Color(0xFF4DB6AC),
    onPrimary = Color(0xFF00201C),
    secondary = Color(0xFF90CAF9),
    background = Color(0xFF0F1514),
    onBackground = Color(0xFFE0E6E4),
    surface = Color(0xFF1B2422),
    onSurface = Color(0xFFE0E6E4),
    onSurfaceVariant = Color(0xFFA7B6B3),
    outlineVariant = Color(0xFF3A4846)
)

@Composable
private fun animasi(warna: Color): Color = animateColorAsState(warna, tween(durationMillis = 500)).value

@Composable
private fun warnaBeranimasi(target: ColorScheme): ColorScheme = target.copy(
    primary = animasi(target.primary),
    onPrimary = animasi(target.onPrimary),
    secondary = animasi(target.secondary),
    background = animasi(target.background),
    onBackground = animasi(target.onBackground),
    surface = animasi(target.surface),
    onSurface = animasi(target.onSurface),
    onSurfaceVariant = animasi(target.onSurfaceVariant),
    outlineVariant = animasi(target.outlineVariant)
)

@Composable
fun App(viewModel: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val state by viewModel.uiState.collectAsState()
    MaterialTheme(colorScheme = warnaBeranimasi(if (state.modeGelap) WarnaGelap else WarnaTerang)) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            if (state.sedangEdit) {
                LayarEditProfil(
                    state = state,
                    onNamaBerubah = viewModel::ubahNama,
                    onBioBerubah = viewModel::ubahBio,
                    onEmailBerubah = viewModel::ubahEmail,
                    onTeleponBerubah = viewModel::ubahTelepon,
                    onLokasiBerubah = viewModel::ubahLokasi,
                    onSimpan = viewModel::simpan,
                    onBatal = viewModel::batalEdit
                )
            } else {
                LayarProfil(
                    profil = state.profil,
                    tampilkanMinat = state.tampilkanMinat,
                    modeGelap = state.modeGelap,
                    onGantiMinat = viewModel::gantiTampilanMinat,
                    onGantiModeGelap = viewModel::gantiModeGelap,
                    onEdit = viewModel::mulaiEdit
                )
            }
        }
    }
}
