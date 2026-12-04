package id.ac.itera.myprofile.model

data class Profil(
    val nama: String,
    val nim: String,
    val prodi: String,
    val bio: String,
    val email: String,
    val telepon: String,
    val lokasi: String,
    val minat: List<String>
) {
    val inisial: String
        get() = nama.split(" ").filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercase() }
}

val profilSaya = Profil(
    nama = "Refin Agus Saaputra",
    nim = "124140126",
    prodi = "Teknik Informatika, ITERA",
    bio = "Mahasiswa Teknik Informatika yang lagi serius belajar Kotlin Multiplatform dan Compose. Suka bikin aplikasi kecil yang beneran kepakai di kampus, misalnya buat lapor fasilitas rusak atau cari tebengan.",
    email = "refin.124140126@student.itera.ac.id",
    telepon = "+62 812-0000-0126",
    lokasi = "Lampung Selatan, Lampung",
    minat = listOf("Kotlin", "Jetpack Compose", "Android", "UI Design", "Git")
)
