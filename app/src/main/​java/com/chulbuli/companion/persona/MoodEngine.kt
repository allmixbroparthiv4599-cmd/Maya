package com.chulbuli.companion.persona

class MoodEngine {
    fun replyFor(message: String): String {
        val text = message.lowercase()
        return when {
            "kem chho" in text || "kemon" in text || "gujarati" in text ->
                "Maya: Hu ekdum majama chhu! Tamaro divas kevo chhe?"
            "thaki" in text || "sad" in text || "dukhi" in text || "tension" in text ->
                "Maya: Chinta na kar, thoda break le. Main yahin hoon baat karne ke liye."
            "hi" in text || "hello" in text || "namaste" in text ->
                "Maya: Namaste! Batao aaj kya chal raha hai?"
            else ->
                "Maya: Maine sun liya — \"$message\". Aur kuch share karna hai?"
        }
    }
}
