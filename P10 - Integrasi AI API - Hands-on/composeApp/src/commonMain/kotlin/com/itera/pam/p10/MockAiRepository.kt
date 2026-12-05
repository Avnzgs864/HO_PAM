package com.itera.pam.p10

import kotlinx.coroutines.delay

class MockAiRepository : AiRepository {
    override suspend fun ask(prompt: String): Result<String> {
        delay(1000)
        return Result.success("Ini jawaban simulasi (mock) untuk prompt:\n\"$prompt\"")
    }
}
