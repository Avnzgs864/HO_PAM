package com.itera.pam.p9

import androidx.compose.runtime.Composable

@Composable
actual fun rememberMintaIzinKamera(onHasil: (Boolean) -> Unit): () -> Unit = { onHasil(hasCameraPermission()) }
