package com.itera.pam.p10

import com.itera.pam.p10.latihan.RealAiRepository

const val GEMINI_MODEL = "gemini-3.5-flash-lite"
const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"

expect fun bacaKunciGemini(): String

fun pilihRepository(): AiRepository {
    val kunci = bacaKunciGemini()
    return if (kunci.isBlank()) MockAiRepository() else RealAiRepository(kunci)
}
