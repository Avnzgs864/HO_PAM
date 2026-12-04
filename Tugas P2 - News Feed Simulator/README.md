# News Feed Simulator

Tugas praktikum Pertemuan 2 mata kuliah IF25-22017 Pengembangan Aplikasi Mobile (ITERA)
Refin Agus Saaputra, 124140126

Aplikasi konsol Kotlin yang mensimulasikan aliran berita kampus. Berita baru datang setiap 2 detik, disaring sesuai kategori yang dipilih, detailnya dimuat secara paralel, lalu jumlah berita yang sudah dibaca disimpan di StateFlow.

## Cara menjalankan

Butuh JDK 17 atau lebih baru. Proyek ini sudah membawa Gradle wrapper, jadi tidak perlu memasang Gradle sendiri.

Lewat terminal di folder proyek:

```
./gradlew run
```

Untuk menjalankan unit test:

```
./gradlew test
```

Di Windows pakai `gradlew.bat run` dan `gradlew.bat test`. Kalau pakai Android Studio atau IntelliJ, buka folder ini lewat File > Open, tunggu Gradle sync, lalu klik tombol run di sebelah `fun main()` pada `Main.kt`.

## Struktur kode

| File | Isi |
|---|---|
| `Berita.kt` | data class `Berita` dan `DetailBerita`, enum `Kategori`, fungsi format `tampilan()`, dan 9 berita contoh |
| `SumberBerita.kt` | `aliranBerita()` yang memancarkan berita tiap 2 detik dengan `flow { }`, serta `ambilIsi()` dan `ambilJumlahKomentar()` yang berjalan di `Dispatchers.IO` |
| `PelacakBaca.kt` | `MutableStateFlow` private untuk jumlah dan id berita yang sudah dibaca, dibuka keluar sebagai `StateFlow` |
| `NewsFeed.kt` | rantai operator `onEach`, `filter`, `map`, `catch` dan `muatDetail()` dengan `async`/`await` |
| `Main.kt` | menjalankan feed untuk kategori Teknologi dan Pendidikan sambil memantau StateFlow jumlah dibaca |
| `NewsFeedTest.kt` | 5 unit test memakai `runTest` dengan waktu virtual |

## Pemetaan ke fitur tugas

1. **Flow berita tiap 2 detik.** `SumberBerita.aliranBerita()` memakai `flow { }` dengan `delay(2000)` lalu `emit(berita)`.
2. **Filter kategori.** `filter { it.kategori in kategori }` di `NewsFeed.beritaPilihan()`.
3. **Transformasi format tampilan.** `map { it.tampilan() }` mengubah `DetailBerita` menjadi teks siap cetak. `onEach` dipakai untuk mencatat berita yang masuk dan menandai berita yang sudah dibaca.
4. **StateFlow jumlah dibaca.** `PelacakBaca.jumlahDibaca`. Berita yang sama tidak dihitung dua kali.
5. **Detail berita secara async.** `muatDetail()` menjalankan `ambilIsi` (700 ms) dan `ambilJumlahKomentar` (500 ms) bersamaan dengan `async`, jadi totalnya 700 ms, bukan 1200 ms. Keduanya berjalan di `Dispatchers.IO` lewat `withContext`.

Bonus:
- **Error handling.** Sumber berita sengaja dibuat gagal di berita ke-9. Exception itu ditangkap oleh operator `.catch` dan diubah menjadi pesan, jadi program tidak crash.
- **Unit test.** Ada 5 test dengan `kotlinx-coroutines-test`. Karena memakai waktu virtual, test selesai dalam hitungan milidetik walaupun ada delay 2 detik.
  - berita masuk tiap 2 detik (3 berita = 6000 ms virtual)
  - detail dimuat paralel (700 ms, bukan 1200 ms)
  - filter dan format benar
  - StateFlow tidak menghitung ganda
  - error ditangkap `.catch`

## Contoh keluaran

```
=== News Feed Simulator ===
Kategori dipilih: Teknologi, Pendidikan
Berita baru masuk setiap 2 detik

>> Jumlah berita dibaca: 0
-- masuk #1 (Teknologi)
[TEKNOLOGI] #1 ITERA luncurkan aplikasi presensi berbasis wajah
    Humas ITERA | 3 menit lalu | 7 komentar
    Ringkasan lengkap berita #1 sudah dimuat dari server.

>> Jumlah berita dibaca: 1
-- masuk #2 (Olahraga)
-- masuk #3 (Pendidikan)
[PENDIDIKAN] #3 Pendaftaran beasiswa tahap dua resmi dibuka
    Bagian Kemahasiswaan | 15 menit lalu | 21 komentar
    Ringkasan lengkap berita #3 sudah dimuat dari server.

>> Jumlah berita dibaca: 2
...
-- masuk #8 (Teknologi)
[TEKNOLOGI] #8 Workshop Compose Multiplatform dibuka untuk umum
    HMIF ITERA | 60 menit lalu | 6 komentar
    Ringkasan lengkap berita #8 sudah dimuat dari server.

>> Jumlah berita dibaca: 5
!! Gagal memuat berita: koneksi ke server berita terputus

Selesai dalam 21.869 detik, total berita dibaca: 5
```

Berita Olahraga dan Hiburan tetap masuk (terlihat di baris `-- masuk`), tetapi tidak ditampilkan karena tersaring oleh `filter`.
