package com.example.correctly

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

class LlmClient {
    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .build()

    suspend fun correctText(text: String, settings: SettingsManager): Result<String> = withContext(Dispatchers.IO) {
        try {
            val url = when (settings.provider) {
                SettingsManager.PROVIDER_GEMINI -> "https://generativelanguage.googleapis.com/v1beta/openai/chat/completions"
                SettingsManager.PROVIDER_GROQ -> "https://api.groq.com/openai/v1/chat/completions"
                SettingsManager.PROVIDER_OPENROUTER -> "https://openrouter.ai/api/v1/chat/completions"
                else -> return@withContext Result.failure(Exception("Unknown provider: ${settings.provider}"))
            }

            // Create JSON payload in standard OpenAI format
            val requestBodyJson = JSONObject().apply {
                put("model", settings.model.trim())
                put("temperature", 0.3)
                
                val messagesArray = JSONArray().apply {
                    put(JSONObject().apply {
                        put("role", "system")
                        put("content", settings.systemInstruction)
                    })
                    put(JSONObject().apply {
                        put("role", "user")
                        put("content", text)
                    })
                }
                put("messages", messagesArray)
            }

            val requestBodyString = requestBodyJson.toString()
            val mediaType = "application/json; charset=utf-8".toMediaType()
            val body = requestBodyString.toRequestBody(mediaType)

            val requestBuilder = Request.Builder()
                .url(url)
                .post(body)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer ${settings.apiKey.trim()}")

            val request = requestBuilder.build()

            client.newCall(request).execute().use { response ->
                val bodyString = response.body?.string() ?: ""
                if (!response.isSuccessful) {
                    val errorMsg = try {
                        JSONObject(bodyString).getJSONObject("error").getString("message")
                    } catch (e: Exception) {
                        "HTTP ${response.code}: ${response.message}"
                    }
                    return@withContext Result.failure(Exception(errorMsg))
                }

                // Parse standard OpenAI response: choices[0].message.content
                val responseJson = JSONObject(bodyString)
                val choicesArray = responseJson.getJSONArray("choices")
                if (choicesArray.length() > 0) {
                    val firstChoice = choicesArray.getJSONObject(0)
                    val messageObj = firstChoice.getJSONObject("message")
                    val content = messageObj.getString("content").trim()
                    Result.success(content)
                } else {
                    Result.failure(Exception("Empty choices in response from LLM provider"))
                }
            }
        } catch (e: IOException) {
            Result.failure(Exception("Network error: ${e.localizedMessage ?: "Unknown error"}", e))
        } catch (e: Exception) {
            Result.failure(Exception("Unexpected error: ${e.localizedMessage ?: "Unknown error"}", e))
        }
    }
}
