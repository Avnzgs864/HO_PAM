package id.ac.itera.myprofile.ui

import androidx.lifecycle.ViewModel
import id.ac.itera.myprofile.model.Profil
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun mulaiEdit() = _uiState.update { it.copy(draft = it.profil, sedangEdit = true) }

    fun batalEdit() = _uiState.update { it.copy(draft = it.profil, sedangEdit = false) }

    fun ubahNama(nilai: String) = ubahDraft { it.copy(nama = nilai) }

    fun ubahBio(nilai: String) = ubahDraft { it.copy(bio = nilai) }

    fun ubahEmail(nilai: String) = ubahDraft { it.copy(email = nilai.trim()) }

    fun ubahTelepon(nilai: String) = ubahDraft { it.copy(telepon = nilai) }

    fun ubahLokasi(nilai: String) = ubahDraft { it.copy(lokasi = nilai) }

    fun simpan() = _uiState.update {
        if (!it.bisaSimpan) it
        else {
            val bersih = it.draft.copy(nama = it.draft.nama.trim(), bio = it.draft.bio.trim(), lokasi = it.draft.lokasi.trim())
            it.copy(profil = bersih, draft = bersih, sedangEdit = false)
        }
    }

    fun gantiModeGelap() = _uiState.update { it.copy(modeGelap = !it.modeGelap) }

    fun gantiTampilanMinat() = _uiState.update { it.copy(tampilkanMinat = !it.tampilkanMinat) }

    private fun ubahDraft(ubah: (Profil) -> Profil) = _uiState.update { it.copy(draft = ubah(it.draft)) }
}
