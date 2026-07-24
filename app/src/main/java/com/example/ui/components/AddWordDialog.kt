package com.example.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.window.Dialog

@Composable
fun AddWordDialog(
    onDismiss: () -> Unit,
    onAddWord: (
        korean: String,
        romanization: String,
        sinhala: String,
        pos: String,
        category: String,
        exampleKorean: String,
        exampleSinhala: String
    ) -> Unit
) {
    var korean by remember { mutableStateOf("") }
    var romanization by remember { mutableStateOf("") }
    var sinhala by remember { mutableStateOf("") }
    var pos by remember { mutableStateOf("Noun") }
    var category by remember { mutableStateOf("Custom") }
    var exampleKorean by remember { mutableStateOf("") }
    var exampleSinhala by remember { mutableStateOf("") }

    var showError by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .testTag("add_word_dialog"),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "➕ Add Custom Word / Vocabulary",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = korean,
                    onValueChange = { korean = it },
                    label = { Text("Korean Word (한국어) *") },
                    placeholder = { Text("e.g. 학교") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_custom_korean"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = romanization,
                    onValueChange = { romanization = it },
                    label = { Text("Romanization / Pronunciation *") },
                    placeholder = { Text("e.g. Hakgyo") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_custom_romanization"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = sinhala,
                    onValueChange = { sinhala = it },
                    label = { Text("Sinhala Meaning (සිංහල තේරුම) *") },
                    placeholder = { Text("e.g. පාසල") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_custom_sinhala"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = pos,
                        onValueChange = { pos = it },
                        label = { Text("Part of Speech") },
                        placeholder = { Text("Noun, Verb...") },
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 6.dp),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = category,
                        onValueChange = { category = it },
                        label = { Text("Category") },
                        placeholder = { Text("Greetings, Work...") },
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 6.dp),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = exampleKorean,
                    onValueChange = { exampleKorean = it },
                    label = { Text("Example Sentence (Korean)") },
                    placeholder = { Text("e.g. 저는 학교에 갑니다.") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = exampleSinhala,
                    onValueChange = { exampleSinhala = it },
                    label = { Text("Example Sentence (Sinhala)") },
                    placeholder = { Text("e.g. මම පාසලට යනවා.") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (showError) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "⚠️ Please fill all required fields (Korean, Romanization, Sinhala).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (korean.isBlank() || romanization.isBlank() || sinhala.isBlank()) {
                            showError = true
                        } else {
                            onAddWord(
                                korean,
                                romanization,
                                sinhala,
                                pos,
                                category,
                                exampleKorean,
                                exampleSinhala
                            )
                            onDismiss()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("save_custom_word_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save to Dictionary")
                }
            }
        }
    }
}
