# My Profile App

Tugas praktikum Minggu 3 dan Minggu 4 mata kuliah IF25-22017 Pengembangan Aplikasi Mobile (ITERA)
Refin Agus Saaputra, 124140126

Aplikasi profil sederhana dengan Kotlin Multiplatform dan Compose Multiplatform. Satu kode UI di `shared/commonMain` dipakai untuk Android dan Desktop.

## Tangkapan layar

| Halaman profil | Setelah tombol minat ditekan |
|---|---|
| <img src="docs/screenshots/1-profil.png" width="260"> | <img src="docs/screenshots/2-minat-terbuka.png" width="260"> |

Tangkapan layar di atas diambil dari target Desktop dengan ukuran jendela 412 x 915.

## Pengembangan Minggu 4: State dan MVVM

| Profil (mode terang) | Edit dengan isian salah | Edit dengan isian benar |
|---|---|---|
| <img src="docs/screenshots/3-profil-terang.png" width="240"> | <img src="docs/screenshots/4-edit-galat.png" width="240"> | <img src="docs/screenshots/5-edit-valid.png" width="240"> |

| Setelah disimpan | Mode gelap |
|---|---|
| <img src="docs/screenshots/6-setelah-simpan.png" width="240"> | <img src="docs/screenshots/7-mode-gelap.png" width="240"> |

- **ProfileUiState** menyimpan profil yang tampil, draft yang sedang diedit, status sedangEdit, modeGelap, dan 	ampilkanMinat. Pesan galat dan isaSimpan dihitung lewat get(), tidak disimpan
- **ProfileViewModel** memegang MutableStateFlow yang private dan membuka StateFlow publik. Semua perubahan memakai update { it.copy(...) }
- **Edit profil dengan state hoisting**: KolomProfil dan LayarEditProfil tidak punya emember. Nilai turun dari state.draft, perubahan naik lewat onNilaiBerubah ke fungsi ViewModel
- **Validasi**: nama minimal 3 huruf dan email harus punya @ dan domain. Tombol Simpan baru aktif kalau isian valid dan ada perubahan. Batal membuang draft
- **Dark mode** disimpan di ViewModel sebagai modeGelap, jadi tidak hilang saat layar diputar. Perpindahan warnanya halus karena setiap warna tema dianimasikan dengan nimateColorAsState selama 500 ms (bonus)

## Fitur

- Header dengan foto profil berbentuk lingkaran (inisial di atas gradasi), nama, NIM, dan program studi
- Bio singkat di kartu "Tentang Saya"
- Daftar informasi kontak: Email, Telepon, dan Lokasi, masing-masing dengan ikon
- Tombol untuk membuka dan menutup kartu "Minat dan Keahlian" dengan animasi `AnimatedVisibility` (bonus)

## Composable yang bisa dipakai ulang

| Composable | Fungsi | Dipakai di |
|---|---|---|
| `ProfileHeader(nama, keterangan, inisial)` | header bergradasi berisi foto, nama, dan keterangan | bagian atas layar |
| `FotoProfil(inisial, ukuran)` | foto profil bulat dengan inisial | di dalam `ProfileHeader` |
| `InfoItem(ikon, label, nilai)` | satu baris informasi dengan ikon bulat, label kecil, dan nilainya | Email, Telepon, Lokasi |
| `ProfileCard(judul) { isi }` | kartu berjudul yang isinya bebas lewat slot lambda | Tentang Saya, Informasi Kontak, Minat dan Keahlian |
| `ChipMinat(teks)` dan `BarisChip(isi)` | label minat berbentuk pil, disusun tiga per baris | kartu Minat dan Keahlian |

Komponen yang dipakai: `Column`, `Row`, `Box`, `Card`, `Text`, `Button`, `Icon`, `HorizontalDivider`, dan `AnimatedVisibility`. Modifier yang dipakai antara lain `clip(CircleShape)`, `background` dengan gradasi, `border`, `padding`, `size`, `fillMaxWidth`, dan `verticalScroll`.

## Struktur proyek

```
shared/src/commonMain/kotlin/id/ac/itera/myprofile/
  App.kt                  tema terang dan gelap, animasi warna, titik masuk UI
  model/Profil.kt         data class Profil dan data profil
  ui/KomponenProfil.kt    composable yang bisa dipakai ulang
  ui/LayarProfil.kt       susunan halaman profil
  ui/LayarEditProfil.kt   form edit profil dan KolomProfil tanpa state
  ui/ProfileUiState.kt    data class state layar
  ui/ProfileViewModel.kt  ViewModel dengan StateFlow
androidApp/               MainActivity untuk Android
desktopApp/               main() untuk Desktop
```

## Cara menjalankan

- **Android:** buka folder ini di Android Studio, tunggu Gradle sync, pilih konfigurasi `androidApp` dan emulator, lalu klik Run.
- **Desktop:** pilih konfigurasi `desktopApp`, atau jalankan dari terminal:

```
./gradlew :desktopApp:run
```

Di Windows pakai `gradlew.bat :desktopApp:run`.
