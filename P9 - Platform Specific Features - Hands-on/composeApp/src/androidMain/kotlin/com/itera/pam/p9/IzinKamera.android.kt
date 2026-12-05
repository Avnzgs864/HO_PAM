package com.itera.pam.p9

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable

@Composable
actual fun rememberMintaIzinKamera(onHasil: (Boolean) -> Unit): () -> Unit {
    val peluncur = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission(), onHasil)
    return { peluncur.launch(Manifest.permission.CAMERA) }
}
