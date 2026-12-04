package newsfeed

enum class Kategori(val label: String) {
    TEKNOLOGI("Teknologi"),
    OLAHRAGA("Olahraga"),
    PENDIDIKAN("Pendidikan"),
    HIBURAN("Hiburan")
}

data class Berita(
    val id: Int,
    val judul: String,
    val kategori: Kategori,
    val sumber: String,
    val menitLalu: Int
)

data class DetailBerita(
    val berita: Berita,
    val isi: String,
    val jumlahKomentar: Int
)

fun DetailBerita.tampilan(): String = buildString {
    appendLine("[${berita.kategori.label.uppercase()}] #${berita.id} ${berita.judul}")
    appendLine("    ${berita.sumber} | ${berita.menitLalu} menit lalu | $jumlahKomentar komentar")
    append("    $isi")
}

val BERITA_CONTOH = listOf(
    Berita(0, "ITERA luncurkan aplikasi presensi berbasis wajah", Kategori.TEKNOLOGI, "Humas ITERA", 3),
    Berita(0, "Tim futsal Informatika lolos ke semifinal", Kategori.OLAHRAGA, "UKM Futsal", 10),
    Berita(0, "Pendaftaran beasiswa tahap dua resmi dibuka", Kategori.PENDIDIKAN, "Bagian Kemahasiswaan", 15),
    Berita(0, "Konser amal mahasiswa digelar akhir pekan", Kategori.HIBURAN, "BEM ITERA", 22),
    Berita(0, "Kotlin Multiplatform makin dilirik startup lokal", Kategori.TEKNOLOGI, "Kabar Teknologi", 30),
    Berita(0, "Lomba lari 5K meriahkan Dies Natalis", Kategori.OLAHRAGA, "Panitia Dies Natalis", 41),
    Berita(0, "Jadwal UTS semester ganjil sudah keluar", Kategori.PENDIDIKAN, "Akademik ITERA", 55),
    Berita(0, "Workshop Compose Multiplatform dibuka untuk umum", Kategori.TEKNOLOGI, "HMIF ITERA", 60),
    Berita(0, "Festival film pendek kampus buka pendaftaran", Kategori.HIBURAN, "UKM Film", 75)
)
