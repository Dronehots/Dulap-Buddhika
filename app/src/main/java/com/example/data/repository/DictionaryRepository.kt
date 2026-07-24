package com.example.data.repository

import com.example.data.dao.DictionaryDao
import com.example.data.dao.RecentSearchDao
import com.example.data.dao.QuizScoreDao
import com.example.data.model.DictionaryEntry
import com.example.data.model.RecentSearch
import com.example.data.model.QuizScore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class DictionaryRepository(
    private val dao: DictionaryDao,
    private val recentSearchDao: RecentSearchDao? = null,
    private val quizScoreDao: QuizScoreDao? = null
) {
    val allEntries: Flow<List<DictionaryEntry>> = dao.getAllEntries()
    val favoriteEntries: Flow<List<DictionaryEntry>> = dao.getFavoriteEntries()
    val totalCount: Flow<Int> = dao.getTotalCount()
    val favoriteCount: Flow<Int> = dao.getFavoriteCount()
    val recentSearches: Flow<List<RecentSearch>> = recentSearchDao?.getRecentSearches() ?: flowOf(emptyList())
    val quizScore: Flow<QuizScore?> = quizScoreDao?.getQuizScore() ?: flowOf(null)

    suspend fun saveQuizScore(currentScore: Int, totalAnswered: Int) {
        if (quizScoreDao == null) return
        val existing = quizScoreDao.getQuizScoreSync()
        val currentHigh = existing?.highScore ?: 0
        val newHigh = maxOf(currentHigh, currentScore)
        val updatedTotal = (existing?.totalPlayed ?: 0) + 1
        
        quizScoreDao.insertOrUpdateScore(
            QuizScore(
                id = 1,
                highScore = newHigh,
                totalPlayed = updatedTotal,
                lastScore = currentScore,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    fun search(query: String, category: String = "All"): Flow<List<DictionaryEntry>> {
        return dao.searchEntries(query, category)
    }

    suspend fun toggleFavorite(id: Int, currentFav: Boolean) {
        dao.setFavorite(id, !currentFav)
    }

    suspend fun updateNotes(id: Int, notes: String) {
        dao.updateNotes(id, notes)
    }

    suspend fun insertCustomEntry(entry: DictionaryEntry) {
        dao.insert(entry)
    }

    suspend fun deleteEntry(id: Int) {
        dao.deleteEntry(id)
    }

    suspend fun saveRecentSearch(query: String) {
        val trimmed = query.trim()
        if (trimmed.length >= 2) {
            recentSearchDao?.insertSearch(RecentSearch(trimmed, System.currentTimeMillis()))
        }
    }

    suspend fun deleteRecentSearch(query: String) {
        recentSearchDao?.deleteSearch(query)
    }

    suspend fun clearRecentSearches() {
        recentSearchDao?.clearAll()
    }
}
