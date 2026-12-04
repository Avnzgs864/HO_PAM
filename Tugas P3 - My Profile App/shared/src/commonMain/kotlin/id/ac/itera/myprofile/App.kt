package id.ac.itera.myprofile

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import id.ac.itera.myprofile.model.profilSaya
import id.ac.itera.myprofile.ui.LayarProfil

private val WarnaProfil = lightColorScheme(
    primary = Color(0xFF00796B),
    onPrimary = Color.White,
    secondary = Color(0xFF1565C0)
)

@Composable
fun App() {
    MaterialTheme(colorScheme = WarnaProfil) {
        Surface(modifier = Modifier.fillMaxSize()) {
            LayarProfil(profilSaya)
        }
    }
}
