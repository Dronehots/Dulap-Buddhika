package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import com.example.components.TtsManager
import com.example.data.model.DictionaryEntry
import com.example.ui.components.AddWordDialog
import com.example.ui.components.AppSettingsDialog
import com.example.ui.components.DictionaryCard
import com.example.ui.components.DictionarySearchBar
import android.widget.Toast
import androidx.compose.material.icons.filled.Share
import androidx.compose.ui.platform.LocalContext
import com.example.ui.components.ExportFavoritesDialog
import com.example.ui.components.FlashcardDialog
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Style
import com.example.ui.components.FeedbackDialog
import com.example.ui.components.OfflineDownloadDialog
import com.example.ui.components.PronunciationPracticeDialog
import com.example.ui.components.RecentSearchesSection
import com.example.ui.components.UserProfileDialog
import com.example.ui.components.WordDetailDialog
import com.example.ui.components.WordOfTheDayCard
import com.example.ui.theme.AppTheme
import com.example.ui.viewmodel.DictionaryViewModel

@Composable
fun DictionaryHomeScreen(
    viewModel: DictionaryViewModel,
    ttsManager: TtsManager,
    modifier: Modifier = Modifier
) {
    val entries by viewModel.entriesState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val predictiveSuggestions by viewModel.predictiveSuggestions.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val onlyFavorites by viewModel.onlyFavorites.collectAsStateWithLifecycle()
    val totalCount by viewModel.totalCount.collectAsStateWithLifecycle()
    val favoriteCount by viewModel.favoriteCount.collectAsStateWithLifecycle()
    val favoriteEntries by viewModel.favoriteEntries.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfileState.collectAsStateWithLifecycle()
    val recentSearches by viewModel.recentSearches.collectAsStateWithLifecycle()
    val currentTheme by viewModel.appTheme.collectAsStateWithLifecycle()
    val wordOfTheDay by viewModel.wordOfTheDay.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val selectedEntry by viewModel.selectedEntry.collectAsStateWithLifecycle()
    var showAddDialog by remember { mutableStateOf(false) }
    var showProfileDialog by remember { mutableStateOf(false) }
    var showSettingsDialog by remember { mutableStateOf(false) }
    var showFeedbackDialog by remember { mutableStateOf(false) }
    var showExportFavoritesDialog by remember { mutableStateOf(false) }
    var showFlashcardDialog by remember { mutableStateOf(false) }
    var showOfflineDownloadDialog by remember { mutableStateOf(false) }
    var practiceEntry by remember { mutableStateOf<DictionaryEntry?>(null) }

    val categoriesList = remember {
        listOf("All", "Greetings", "Work", "Survival", "Travel", "Food", "Numbers", "TOPIK 1", "Grammar", "Custom")
    }

    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Header Banner
            Surface(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "한국어 - සිංහල ශබ්දකෝෂය",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Korean Sinhala Dictionary",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onPrimary,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Feedback / Ask Question Button
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f),
                                modifier = Modifier
                                    .size(44.dp)
                                    .clickable { showFeedbackDialog = true }
                                    .testTag("ask_report_button")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Email,
                                        contentDescription = "Ask Questions & Report",
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            // Settings Button
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f),
                                modifier = Modifier
                                    .size(44.dp)
                                    .clickable { showSettingsDialog = true }
                                    .testTag("app_settings_button")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Settings,
                                        contentDescription = "App Settings",
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            // User Profile Button
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f),
                                modifier = Modifier
                                    .size(44.dp)
                                    .clickable { showProfileDialog = true }
                                    .testTag("user_profile_button")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = "My Personal Details",
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Reusable SearchBar Component in Compose (Korean & Sinhala Lookup)
                    DictionarySearchBar(
                        query = searchQuery,
                        onQueryChange = { viewModel.onSearchQueryChanged(it) },
                        suggestions = predictiveSuggestions,
                        onSuggestionClick = { entry ->
                            viewModel.onSearchQueryChanged(entry.korean)
                            viewModel.saveRecentSearch(entry.korean)
                            viewModel.selectedEntry.value = entry
                        }
                    )

                    // Recent Searches List (Persisted via Room)
                    RecentSearchesSection(
                        recentSearches = recentSearches,
                        onSearchSelected = { query ->
                            viewModel.onSearchQueryChanged(query)
                        },
                        onRemoveSearch = { query ->
                            viewModel.removeRecentSearch(query)
                        },
                        onClearAll = {
                            viewModel.clearRecentSearches()
                        }
                    )
                }
            }

            // Word of the Day Feature (Visible on main view when not searching)
            if (searchQuery.isBlank() && !onlyFavorites) {
                Spacer(modifier = Modifier.height(12.dp))
                WordOfTheDayCard(
                    entry = wordOfTheDay,
                    onCardClick = { viewModel.selectedEntry.value = it },
                    onToggleFavorite = { viewModel.toggleFavorite(it) },
                    onShuffle = { viewModel.shuffleWordOfTheDay() },
                    ttsManager = ttsManager,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Quick Stats & Favorites Toggle Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "📚 $totalCount Words Offline",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Favorites Only Toggle Button
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (onlyFavorites) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (onlyFavorites) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .clickable { viewModel.toggleFavoritesFilter() }
                            .testTag("starred_filter_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (onlyFavorites) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Starred Filter",
                                tint = if (onlyFavorites) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Starred ($favoriteCount)",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (onlyFavorites) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Speaking Practice Mic Button
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)
                        ),
                        modifier = Modifier
                            .clickable {
                                val target = entries.firstOrNull() ?: wordOfTheDay
                                if (target != null) {
                                    practiceEntry = target
                                } else {
                                    Toast.makeText(context, "No dictionary word available to practice", Toast.LENGTH_SHORT).show()
                                }
                            }
                            .testTag("speaking_practice_top_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Speaking Practice",
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Practice Mic",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Flashcard Study Mode Button
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.8f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)
                        ),
                        modifier = Modifier
                            .clickable {
                                if (favoriteCount == 0) {
                                    Toast.makeText(context, "Star/favorite some words to study with flashcards!", Toast.LENGTH_SHORT).show()
                                } else {
                                    showFlashcardDialog = true
                                }
                            }
                            .testTag("flashcard_study_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Style,
                                contentDescription = "Flashcard Study",
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Flashcards",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Offline Download Manager Button
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                        ),
                        modifier = Modifier
                            .clickable {
                                showOfflineDownloadDialog = true
                            }
                            .testTag("offline_db_top_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CloudDownload,
                                contentDescription = "Offline DB",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Offline DB",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Export Favorites CSV Button
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier
                            .clickable {
                                if (favoriteCount == 0) {
                                    Toast.makeText(context, "No starred words to export yet!", Toast.LENGTH_SHORT).show()
                                } else {
                                    showExportFavoritesDialog = true
                                }
                            }
                            .testTag("export_favorites_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Export Favorites CSV",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Export CSV",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Category Chips Row
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categoriesList) { cat ->
                    val isSelected = selectedCategory == cat && !onlyFavorites
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.onCategorySelected(cat) },
                        label = { Text(cat) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("category_chip_$cat")
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Dictionary Word List
            if (entries.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if (onlyFavorites) "⭐" else "🔍",
                            fontSize = 48.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = if (onlyFavorites) "No Starred Words Saved Yet" else "No dictionary entry found for '$searchQuery'",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (onlyFavorites) "Tap the bookmark icon on any Korean or Sinhala word card to save it here for quick reference!" else "Try searching in Hangul, Romanized English, or Sinhala script, or tap (+) to add a custom word!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(entries, key = { it.id }) { entry ->
                        DictionaryCard(
                            entry = entry,
                            onCardClick = { viewModel.selectedEntry.value = entry },
                            onTtsClick = { ttsManager.speakKorean(entry.korean) },
                            onFavoriteClick = { viewModel.toggleFavorite(entry) },
                            onPracticeClick = { practiceEntry = entry }
                        )
                    }
                }
            }
        }

        // Floating Action Button to Add Custom Word
        FloatingActionButton(
            onClick = { showAddDialog = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 20.dp, end = 20.dp)
                .testTag("add_custom_word_fab"),
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = "Add custom word")
        }

        // Dialogs
        selectedEntry?.let { entry ->
            WordDetailDialog(
                entry = entry,
                onDismiss = { viewModel.selectedEntry.value = null },
                onTtsSpeak = { ttsManager.speakKorean(it) },
                onToggleFavorite = { viewModel.toggleFavorite(entry) },
                onSaveNotes = { notes -> viewModel.saveUserNotes(entry.id, notes) },
                onDeleteCustomEntry = { viewModel.deleteEntry(entry.id) }
            )
        }

        if (showAddDialog) {
            AddWordDialog(
                onDismiss = { showAddDialog = false },
                onAddWord = { k, r, s, pos, cat, ek, es ->
                    viewModel.addCustomWord(k, r, s, pos, cat, ek, es)
                }
            )
        }

        if (showProfileDialog) {
            UserProfileDialog(
                profileData = userProfile,
                onDismiss = { showProfileDialog = false },
                onSaveProfile = { newProfile ->
                    viewModel.updateUserProfile(newProfile)
                }
            )
        }

        if (showSettingsDialog) {
            AppSettingsDialog(
                currentTheme = currentTheme,
                onThemeSelected = { theme -> viewModel.setAppTheme(theme) },
                onOpenProfile = { showProfileDialog = true },
                onOpenFeedback = { showFeedbackDialog = true },
                onOpenOfflineManager = { showOfflineDownloadDialog = true },
                onDismiss = { showSettingsDialog = false }
            )
        }

        if (showOfflineDownloadDialog) {
            OfflineDownloadDialog(
                onDismiss = { showOfflineDownloadDialog = false }
            )
        }

        if (showFeedbackDialog) {
            FeedbackDialog(
                userProfile = userProfile,
                onDismiss = { showFeedbackDialog = false }
            )
        }

        if (showExportFavoritesDialog) {
            ExportFavoritesDialog(
                favoriteEntries = favoriteEntries,
                onDismiss = { showExportFavoritesDialog = false }
            )
        }

        if (showFlashcardDialog) {
            FlashcardDialog(
                favoriteEntries = favoriteEntries,
                ttsManager = ttsManager,
                onDismiss = { showFlashcardDialog = false }
            )
        }

        practiceEntry?.let { entry ->
            PronunciationPracticeDialog(
                initialEntry = entry,
                allEntries = entries,
                ttsManager = ttsManager,
                onDismiss = { practiceEntry = null }
            )
        }
    }
}
