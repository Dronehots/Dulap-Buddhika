package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dictionary_entries")
data class DictionaryEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val korean: String,             // e.g. 안녕하세요
    val romanization: String,       // e.g. Annyeonghaseyo
    val sinhala: String,            // e.g. ආයුබෝවන් (Subha Dhavasak / Hello)
    val pos: String,                // e.g. Greeting, Noun, Verb, Adjective, Expression
    val category: String,           // e.g. Greetings, Daily, Travel, Food, Work, Numbers, TOPIK 1, Grammar
    val level: String = "Beginner", // Beginner, Intermediate, Advanced
    val exampleKorean: String = "",
    val exampleRomanization: String = "",
    val exampleSinhala: String = "",
    val isFavorite: Boolean = false,
    val userNotes: String = "",
    val isCustom: Boolean = false
)
