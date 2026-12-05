package com.itera.pam.p10

interface AiRepository {
    suspend fun ask(prompt: String): Result<String>
}
