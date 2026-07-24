package com.example.data.model

data class GrammarExample(
    val korean: String,
    val romanization: String,
    val sinhala: String,
    val english: String
)

data class GrammarRule(
    val id: String,
    val pattern: String,
    val romanization: String,
    val category: String,
    val sinhalaTitle: String,
    val englishMeaning: String,
    val level: String,
    val formationRule: String,
    val formationSinhala: String,
    val explanation: String,
    val examples: List<GrammarExample>
)
