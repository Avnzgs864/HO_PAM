package com.itera.pam.p9

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.unit.Density
import androidx.compose.ui.use
import com.itera.pam.p9.di.initKoin
import com.itera.pam.p9.latihan.Handson1Screen
import com.itera.pam.p9.latihan.Handson2Screen
import com.itera.pam.p9.latihan.Handson3Screen
import org.jetbrains.skia.EncodedImageFormat
import org.koin.core.context.GlobalContext
import java.io.File

@OptIn(ExperimentalComposeUiApi::class)
fun jepret(nama: String, folder: File, klik: Offset? = null, isi: @Composable () -> Unit) {
    ImageComposeScene(width = 720, height = 520, density = Density(1.5f)) {
        MaterialTheme { Surface { isi() } }
    }.use { scene ->
        scene.render(0)
        if (klik != null) {
            scene.sendPointerEvent(PointerEventType.Press, klik)
            scene.sendPointerEvent(PointerEventType.Release, klik)
            scene.render(100_000_000)
            scene.sendPointerEvent(PointerEventType.Press, klik)
            scene.sendPointerEvent(PointerEventType.Release, klik)
        }
        val gambar = scene.render(200_000_000)
        val data = gambar.encodeToData(EncodedImageFormat.PNG) ?: return
        File(folder, "$nama.png").writeBytes(data.bytes)
        println("tersimpan $nama.png")
    }
}

fun main(args: Array<String>) {
    if (GlobalContext.getOrNull() == null) initKoin()
    val folder = File(args.firstOrNull() ?: ".").apply { mkdirs() }
    jepret("ho-p9-desktop-h1-getar", folder, Offset(90f, 120f)) { Handson1Screen() }
    jepret("ho-p9-desktop-h2-izin", folder, Offset(120f, 170f)) { Handson2Screen() }
    jepret("ho-p9-desktop-h3-koin", folder) { Handson3Screen() }
}
