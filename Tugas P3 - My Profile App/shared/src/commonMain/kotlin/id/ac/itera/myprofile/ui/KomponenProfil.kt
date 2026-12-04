package id.ac.itera.myprofile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FotoProfil(inisial: String, ukuran: Int = 104, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(ukuran.dp)
            .clip(CircleShape)
            .background(Brush.linearGradient(listOf(Color(0xFF26A69A), Color(0xFF1565C0))))
            .border(4.dp, Color.White, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            inisial,
            color = Color.White,
            fontSize = (ukuran / 2.6).sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ProfileHeader(nama: String, keterangan: String, inisial: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF00695C), Color(0xFF00897B))),
                RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
            )
            .padding(top = 32.dp, bottom = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            FotoProfil(inisial)
            Text(
                nama,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 12.dp)
            )
            Text(keterangan, color = Color.White.copy(alpha = 0.85f), fontSize = 14.sp)
        }
    }
}

@Composable
fun InfoItem(ikon: ImageVector, label: String, nilai: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(ikon, contentDescription = label, tint = MaterialTheme.colorScheme.primary)
        }
        Column(modifier = Modifier.padding(start = 14.dp)) {
            Text(label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(nilai, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun ProfileCard(judul: String, isi: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                judul,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            isi()
        }
    }
}

@Composable
fun ChipMinat(teks: String) {
    Box(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f), RoundedCornerShape(50))
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(teks, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
fun BarisChip(isi: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        isi.chunked(3).forEach { baris ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                baris.forEach { ChipMinat(it) }
            }
        }
    }
}

@Preview
@Composable
fun PreviewProfileHeader() {
    MaterialTheme { ProfileHeader("Refin Agus Saaputra", "124140126", "RA") }
}

@Preview
@Composable
fun PreviewInfoItem() {
    MaterialTheme {
        ProfileCard("Kontak") {
            InfoItem(Icons.Default.Email, "Email", "refin.124140126@student.itera.ac.id")
        }
    }
}
