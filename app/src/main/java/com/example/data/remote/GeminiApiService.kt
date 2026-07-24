package com.example.data.remote

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class GeminiApiService {

    suspend fun translateOrExplain(
        promptText: String,
        mode: String // "KR_TO_SIN", "SIN_TO_KR", "GRAMMAR"
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "⚠️ Gemini API Key not configured in Secrets. Please add GEMINI_API_KEY to test AI features."
        }

        val systemPrompt = when (mode) {
            "KR_TO_SIN" -> """
                You are an expert Korean-Sinhala translator and linguistic assistant.
                Translate the input Korean sentence into Sinhala accurately and naturally.
                Provide:
                1. 🇱🇰 Sinhala Translation (සිංහල පරිවර්තනය)
                2. 🔤 Romanization / Pronunciation Guide (උච්චාරණය)
                3. 📚 Key Vocabulary & Particles breakdown in Sinhala
                Keep the formatting clear with bullet points and bold titles.
            """.trimIndent()

            "SIN_TO_KR" -> """
                You are an expert Sinhala-Korean translator.
                Translate the input Sinhala sentence into Korean.
                Provide:
                1. 🇰🇷 Formal / Polite Korean (존댓말 / හැදියාවෙන් කතා කරන ක්‍රමය)
                2. 🇰🇷 Informal Korean (반말 / යහළුවන් අතර කතා කරන ක්‍රමය)
                3. 🔤 Romanization (උච්චාරණය)
                4. 💡 Usage Tips or Context in Sinhala
            """.trimIndent()

            "GRAMMAR" -> """
                You are a patient Korean grammar teacher for Sinhala native speakers.
                Explain the requested Korean grammar rule or sentence structure in clear Sinhala language.
                Give 2-3 practical examples with Korean, Romanization, and Sinhala translation.
            """.trimIndent()

            else -> "Translate between Korean and Sinhala clearly."
        }

        val modelName = "gemini-2.5-flash"
        val fallbackModelName = "gemini-1.5-flash"

        suspend fun callModel(mName: String): String {
            val url = URL("https://generativelanguage.googleapis.com/v1beta/models/$mName:generateContent?key=$apiKey")
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.setRequestProperty("Content-Type", "application/json")
            conn.doOutput = true
            conn.connectTimeout = 25000
            conn.readTimeout = 25000

            val jsonBody = JSONObject().apply {
                put("systemInstruction", JSONObject().apply {
                    put("parts", JSONArray().put(JSONObject().put("text", systemPrompt)))
                })
                put("contents", JSONArray().put(JSONObject().apply {
                    put("parts", JSONArray().put(JSONObject().put("text", promptText)))
                }))
            }

            OutputStreamWriter(conn.outputStream).use { writer ->
                writer.write(jsonBody.toString())
                writer.flush()
            }

            if (conn.responseCode == 200) {
                val responseString = conn.inputStream.bufferedReader().use { it.readText() }
                val root = JSONObject(responseString)
                val candidates = root.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val first = candidates.getJSONObject(0)
                    val content = first.optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        return parts.getJSONObject(0).optString("text", "No result returned.")
                    }
                }
                return "Could not parse translation response."
            } else {
                val errorString = conn.errorStream?.bufferedReader()?.use { it.readText() } ?: "Error ${conn.responseCode}"
                throw Exception("HTTP ${conn.responseCode}: $errorString")
            }
        }

        try {
            return@withContext callModel(modelName)
        } catch (e: Exception) {
            try {
                return@withContext callModel(fallbackModelName)
            } catch (e2: Exception) {
                return@withContext "API Error: ${e.message}"
            }
        }
    }
}
