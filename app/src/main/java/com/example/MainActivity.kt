package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.components.TtsManager
import com.example.ui.components.BottomNavBar
import com.example.ui.components.ScreenTab
import com.example.ui.screens.AiTranslatorScreen
import com.example.ui.screens.DictionaryHomeScreen
import com.example.ui.screens.GrammarScreen
import com.example.ui.screens.PhrasebookScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.AppTheme
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.DictionaryViewModel

class MainActivity : ComponentActivity() {
    private var ttsManager: TtsManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ttsManager = TtsManager(this)

        setContent {
            val viewModel: DictionaryViewModel = viewModel()
            val appTheme by viewModel.appTheme.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val darkTheme = when (appTheme) {
                AppTheme.SYSTEM -> systemDark
                AppTheme.LIGHT -> false
                AppTheme.DARK -> true
            }

            MyApplicationTheme(darkTheme = darkTheme) {
                MainAppScreen(
                    ttsManager = ttsManager!!,
                    viewModel = viewModel
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        ttsManager?.shutdown()
    }
}

@Composable
fun MainAppScreen(
    ttsManager: TtsManager,
    viewModel: DictionaryViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(ScreenTab.DICTIONARY) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Crossfade(targetState = selectedTab, label = "TabCrossfade") { tab ->
                when (tab) {
                    ScreenTab.DICTIONARY -> DictionaryHomeScreen(
                        viewModel = viewModel,
                        ttsManager = ttsManager
                    )
                    ScreenTab.PHRASEBOOK -> PhrasebookScreen(
                        ttsManager = ttsManager
                    )
                    ScreenTab.GRAMMAR -> GrammarScreen(
                        ttsManager = ttsManager
                    )
                    ScreenTab.AI_TRANSLATE -> AiTranslatorScreen(
                        viewModel = viewModel,
                        ttsManager = ttsManager
                    )
                    ScreenTab.QUIZ -> QuizScreen(
                        viewModel = viewModel,
                        ttsManager = ttsManager
                    )
                }
            }
        }
    }
}
