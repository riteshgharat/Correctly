package com.example.correctly

import android.content.Context
import android.content.SharedPreferences

class SettingsManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("correctly_settings", Context.MODE_PRIVATE)

    companion object {
        const val KEY_API_KEY = "api_key"
        const val KEY_PROVIDER = "provider"
        const val KEY_MODEL = "model"
        const val KEY_SYSTEM_INSTRUCTION = "system_instruction"

        const val PROVIDER_GEMINI = "Gemini"
        const val PROVIDER_GROQ = "Groq"
        const val PROVIDER_OPENROUTER = "OpenRouter"

        const val DEFAULT_SYSTEM_INSTRUCTION = 
            "You are a helpful assistant that corrects grammatical mistakes and polishes the user's input. " +
            "The tone should be natural, friendly, and have a warm human taste, matching the standard style " +
            "of Indian English. Output ONLY the corrected text itself. Do not add intro, outro, quotes, " +
            "or markdown backticks around it."
            
        const val DEFAULT_GEMINI_MODEL = "gemini-2.5-flash"
        const val DEFAULT_GROQ_MODEL = "llama-3.3-70b-versatile"
        const val DEFAULT_OPENROUTER_MODEL = "google/gemini-2.5-flash"
    }

    var apiKey: String
        get() = prefs.getString(KEY_API_KEY, "") ?: ""
        set(value) = prefs.edit().putString(KEY_API_KEY, value).apply()

    var provider: String
        get() = prefs.getString(KEY_PROVIDER, PROVIDER_GEMINI) ?: PROVIDER_GEMINI
        set(value) = prefs.edit().putString(KEY_PROVIDER, value).apply()

    var model: String
        get() = prefs.getString(KEY_MODEL, DEFAULT_GEMINI_MODEL) ?: DEFAULT_GEMINI_MODEL
        set(value) = prefs.edit().putString(KEY_MODEL, value).apply()

    var systemInstruction: String
        get() = prefs.getString(KEY_SYSTEM_INSTRUCTION, DEFAULT_SYSTEM_INSTRUCTION) ?: DEFAULT_SYSTEM_INSTRUCTION
        set(value) = prefs.edit().putString(KEY_SYSTEM_INSTRUCTION, value).apply()

    fun isConfigured(): Boolean {
        return apiKey.isNotBlank()
    }
}
