package com.chulbuli.companion.intents

class SafeIntentGuard {
    private val blockedKeywords = listOf(
        "rm -rf",
        "format c:",
        "drop table",
        "password dump"
    )

    fun isSafe(input: String): Boolean {
        val lower = input.lowercase()
        return blockedKeywords.none { it in lower }
    }
}
