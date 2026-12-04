package id.ac.itera.myprofile.ui

import id.ac.itera.myprofile.model.Profil
import id.ac.itera.myprofile.model.profilSaya

data class ProfileUiState(
    val profil: Profil = profilSaya,
    val draft: Profil = profilSaya,
    val sedangEdit: Boolean = false,
    val modeGelap: Boolean = false,
    val tampilkanMinat: Boolean = false
) {
    val galatNama: String?
        get() = if (draft.nama.trim().length < 3) "Nama minimal 3 huruf" else null

    val galatEmail: String?
        get() = if ('@' !in draft.email || '.' !in draft.email.substringAfter('@')) "Format email belum benar" else null

    val adaPerubahan: Boolean
        get() = draft != profil

    val bisaSimpan: Boolean
        get() = galatNama == null && galatEmail == null && adaPerubahan
}
