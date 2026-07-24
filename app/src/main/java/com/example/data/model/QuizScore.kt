package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_scores")
data class QuizScore(
    @PrimaryKey val id: Int = 1,
    val highScore: Int = 0,
    val totalPlayed: Int = 0,
    val lastScore: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)
