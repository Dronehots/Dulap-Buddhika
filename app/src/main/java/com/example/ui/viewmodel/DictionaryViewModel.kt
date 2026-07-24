package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.AppDatabase
import com.example.data.model.DictionaryEntry
import com.example.data.remote.GeminiApiService
import com.example.data.repository.DictionaryRepository
import com.example.ui.theme.AppTheme
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface AiTranslationUiState {
    object Idle : AiTranslationUiState
    object Loading : AiTranslationUiState
    data class Success(val result: String) : AiTranslationUiState
    data class Error(val message: String) : AiTranslationUiState
}

data class QuizQuestion(
    val entry: DictionaryEntry,
    val options: List<String>, // Sinhala definitions
    val correctAnswerIndex: Int
)

class DictionaryViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application, viewModelScope)
    private val repository = DictionaryRepository(db.dictionaryDao(), db.recentSearchDao(), db.quizScoreDao())
    private val geminiService = GeminiApiService()

    // App Settings & Theme State
    private val prefs = application.getSharedPreferences("app_settings", Context.MODE_PRIVATE)
    val appTheme = MutableStateFlow(
        when (prefs.getString("app_theme", "SYSTEM")) {
            "LIGHT" -> AppTheme.LIGHT
            "DARK" -> AppTheme.DARK
            else -> AppTheme.SYSTEM
        }
    )

    fun setAppTheme(theme: AppTheme) {
        appTheme.value = theme
        prefs.edit().putString("app_theme", theme.name).apply()
    }

    // User Profile State
    val userProfileState = MutableStateFlow(com.example.ui.components.UserProfileData())

    fun updateUserProfile(newProfile: com.example.ui.components.UserProfileData) {
        userProfileState.value = newProfile
    }

    // Recent Searches State
    val recentSearches: StateFlow<List<com.example.data.model.RecentSearch>> = repository.recentSearches.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Word of the Day State
    private val wordOfTheDaySeed = MutableStateFlow(0)

    val wordOfTheDay: StateFlow<DictionaryEntry?> = combine(
        repository.allEntries,
        wordOfTheDaySeed
    ) { entries, shuffleOffset ->
        if (entries.isEmpty()) null
        else {
            val epochDay = java.time.LocalDate.now().toEpochDay()
            val combinedSeed = kotlin.math.abs((epochDay + shuffleOffset).hashCode())
            val index = combinedSeed % entries.size
            entries[index]
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    fun shuffleWordOfTheDay() {
        wordOfTheDaySeed.value += 1
    }

    fun saveRecentSearch(query: String) {
        viewModelScope.launch {
            repository.saveRecentSearch(query)
        }
    }

    fun removeRecentSearch(query: String) {
        viewModelScope.launch {
            repository.deleteRecentSearch(query)
        }
    }

    fun clearRecentSearches() {
        viewModelScope.launch {
            repository.clearRecentSearches()
        }
    }

    // Search & Filter State
    val searchQuery = MutableStateFlow("")
    val selectedCategory = MutableStateFlow("All")
    val onlyFavorites = MutableStateFlow(false)

    // Predictive suggestions flow calculated in real-time as user types
    val predictiveSuggestions: StateFlow<List<DictionaryEntry>> = combine(
        searchQuery,
        repository.allEntries
    ) { query, entries ->
        val cleanQuery = query.trim()
        if (cleanQuery.isBlank()) {
            emptyList()
        } else {
            entries.asSequence()
                .filter { entry ->
                    entry.korean.contains(cleanQuery, ignoreCase = true) ||
                    entry.sinhala.contains(cleanQuery, ignoreCase = true) ||
                    entry.romanization.contains(cleanQuery, ignoreCase = true) ||
                    entry.category.contains(cleanQuery, ignoreCase = true)
                }
                .sortedWith(
                    compareByDescending<DictionaryEntry> {
                        it.korean.startsWith(cleanQuery, ignoreCase = true) ||
                        it.sinhala.startsWith(cleanQuery, ignoreCase = true) ||
                        it.romanization.startsWith(cleanQuery, ignoreCase = true)
                    }.thenBy { it.korean.length }
                )
                .take(5)
                .toList()
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Flow for dictionary entries based on query, category, and favorite toggle
    @OptIn(ExperimentalCoroutinesApi::class)
    val entriesState: StateFlow<List<DictionaryEntry>> = combine(
        searchQuery,
        selectedCategory,
        onlyFavorites
    ) { query, category, favOnly ->
        Triple(query, category, favOnly)
    }.flatMapLatest { (query, category, favOnly) ->
        if (favOnly) {
            if (query.isBlank() && category == "All") {
                repository.favoriteEntries
            } else {
                repository.search(query.trim(), category).map { list ->
                    list.filter { it.isFavorite }
                }
            }
        } else if (query.isBlank() && category == "All") {
            repository.allEntries
        } else {
            repository.search(query.trim(), category)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val totalCount: StateFlow<Int> = repository.totalCount.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    val favoriteCount: StateFlow<Int> = repository.favoriteCount.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    val favoriteEntries: StateFlow<List<DictionaryEntry>> = repository.favoriteEntries.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // AI Translation State
    private val _aiState = MutableStateFlow<AiTranslationUiState>(AiTranslationUiState.Idle)
    val aiState: StateFlow<AiTranslationUiState> = _aiState.asStateFlow()

    // Selected Word Detail Dialog
    val selectedEntry = MutableStateFlow<DictionaryEntry?>(null)

    // Quiz State
    val quizQuestion = MutableStateFlow<QuizQuestion?>(null)
    val quizScore = MutableStateFlow(0)
    val quizTotal = MutableStateFlow(0)
    val quizSelectedOption = MutableStateFlow<Int?>(null)
    val quizIsAnswered = MutableStateFlow(false)

    val quizHighScore: StateFlow<Int> = repository.quizScore
        .map { it?.highScore ?: 0 }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    fun onSearchQueryChanged(newQuery: String) {
        searchQuery.value = newQuery
        if (newQuery.trim().length >= 2) {
            saveRecentSearch(newQuery)
        }
    }

    fun onCategorySelected(category: String) {
        selectedCategory.value = category
    }

    fun toggleFavoritesFilter() {
        onlyFavorites.value = !onlyFavorites.value
    }

    fun toggleFavorite(entry: DictionaryEntry) {
        viewModelScope.launch {
            repository.toggleFavorite(entry.id, entry.isFavorite)
        }
    }

    fun saveUserNotes(id: Int, notes: String) {
        viewModelScope.launch {
            repository.updateNotes(id, notes)
            // Refresh selected entry if active
            selectedEntry.value?.let {
                if (it.id == id) {
                    selectedEntry.value = it.copy(userNotes = notes)
                }
            }
        }
    }

    fun addCustomWord(
        korean: String,
        romanization: String,
        sinhala: String,
        pos: String,
        category: String,
        exampleKorean: String,
        exampleSinhala: String
    ) {
        viewModelScope.launch {
            val newEntry = DictionaryEntry(
                korean = korean.trim(),
                romanization = romanization.trim(),
                sinhala = sinhala.trim(),
                pos = pos.ifBlank { "Noun" },
                category = category.ifBlank { "Custom" },
                exampleKorean = exampleKorean.trim(),
                exampleSinhala = exampleSinhala.trim(),
                isCustom = true
            )
            repository.insertCustomEntry(newEntry)
        }
    }

    fun deleteEntry(id: Int) {
        viewModelScope.launch {
            repository.deleteEntry(id)
            if (selectedEntry.value?.id == id) {
                selectedEntry.value = null
            }
        }
    }

    // AI Translation Call
    fun translateWithGemini(prompt: String, mode: String) {
        if (prompt.isBlank()) return
        _aiState.value = AiTranslationUiState.Loading
        viewModelScope.launch {
            try {
                val response = geminiService.translateOrExplain(prompt, mode)
                _aiState.value = AiTranslationUiState.Success(response)
            } catch (e: Exception) {
                _aiState.value = AiTranslationUiState.Error(e.localizedMessage ?: "Failed to query AI")
            }
        }
    }

    fun clearAiState() {
        _aiState.value = AiTranslationUiState.Idle
    }

    // Generate Quiz Question from repository entries
    fun generateNextQuizQuestion() {
        val currentEntries = entriesState.value
        if (currentEntries.size < 4) return

        quizSelectedOption.value = null
        quizIsAnswered.value = false

        val target = currentEntries.random()
        val distractorPool = currentEntries.filter { it.id != target.id }.shuffled().take(3)
        val optionsList = (distractorPool + target).shuffled()
        val correctIdx = optionsList.indexOf(target)

        quizQuestion.value = QuizQuestion(
            entry = target,
            options = optionsList.map { "${it.sinhala} (${it.romanization})" },
            correctAnswerIndex = correctIdx
        )
    }

    fun submitQuizAnswer(selectedIndex: Int) {
        if (quizIsAnswered.value) return
        quizSelectedOption.value = selectedIndex
        quizIsAnswered.value = true

        val q = quizQuestion.value ?: return
        quizTotal.value += 1
        if (selectedIndex == q.correctAnswerIndex) {
            quizScore.value += 1
        }

        viewModelScope.launch {
            repository.saveQuizScore(quizScore.value, quizTotal.value)
        }
    }

    fun resetQuizSession() {
        quizScore.value = 0
        quizTotal.value = 0
        generateNextQuizQuestion()
    }
}
