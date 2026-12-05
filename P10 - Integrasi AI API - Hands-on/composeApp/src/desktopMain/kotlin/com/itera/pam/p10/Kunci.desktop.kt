package com.itera.pam.p10

import java.io.File
import java.util.Properties

actual fun bacaKunciGemini(): String {
    System.getenv("GEMINI_API_KEY")?.takeIf { it.isNotBlank() }?.let { return it }
    val berkas = listOf(File("local.properties"), File("../local.properties")).firstOrNull { it.exists() } ?: return ""
    return Properties().apply { berkas.inputStream().use { load(it) } }.getProperty("GEMINI_API_KEY").orEmpty().trim()
}
