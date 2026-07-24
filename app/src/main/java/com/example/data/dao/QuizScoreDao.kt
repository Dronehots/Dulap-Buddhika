package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.QuizScore
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizScoreDao {
    @Query("SELECT * FROM quiz_scores WHERE id = 1 LIMIT 1")
    fun getQuizScore(): Flow<QuizScore?>

    @Query("SELECT * FROM quiz_scores WHERE id = 1 LIMIT 1")
    suspend fun getQuizScoreSync(): QuizScore?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateScore(score: QuizScore)
}
