package com.itera.pam.p9

import androidx.compose.runtime.Composable

@Composable
expect fun rememberMintaIzinKamera(onHasil: (Boolean) -> Unit): () -> Unit
