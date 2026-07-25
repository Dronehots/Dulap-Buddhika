package com.example.components

import android.content.Context
import android.speech.tts.TextToSpeech
import android.widget.Toast
import java.util.Locale

class TtsManager(private val context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    var isInitialized = false
        private set

    var currentSpeechRate: Float = 0.85f
        private set

    init {
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.KOREAN)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Try fallback to Locale.KOREA
                val fallbackResult = tts?.setLanguage(Locale.KOREA)
                if (fallbackResult == TextToSpeech.LANG_MISSING_DATA || fallbackResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    isInitialized = false
                } else {
                    isInitialized = true
                    tts?.setSpeechRate(currentSpeechRate)
                }
            } else {
                isInitialized = true
                tts?.setSpeechRate(currentSpeechRate) // Slower pace by default for learners
            }
        }
    }

    fun setSpeedRate(rate: Float) {
        currentSpeechRate = rate
        if (isInitialized) {
            tts?.setSpeechRate(rate)
        }
    }

    fun speakKorean(text: String, speedRate: Float? = null) {
        val rateToUse = speedRate ?: currentSpeechRate
        if (isInitialized && tts != null) {
            tts?.setSpeechRate(rateToUse)
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "KoreanWordId_${System.currentTimeMillis()}")
        } else {
            Toast.makeText(context, "🔊 Korean TTS: $text", Toast.LENGTH_SHORT).show()
        }
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
    }
}

