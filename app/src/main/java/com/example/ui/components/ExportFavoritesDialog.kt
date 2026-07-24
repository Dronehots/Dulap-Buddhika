package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.content.FileProvider
import com.example.data.model.DictionaryEntry
import java.io.File

@Composable
fun ExportFavoritesDialog(
    favoriteEntries: List<DictionaryEntry>,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val csvContent = remember(favoriteEntries) {
        generateCsvText(favoriteEntries)
    }

    val previewLines = remember(csvContent) {
        csvContent.lines().take(6).joinToString("\n")
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .testTag("export_favorites_dialog"),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = "Starred Favorites",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Export Favorites (CSV)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "තරු ලකුණු කළ වචන පිටතට ගන්න (${favoriteEntries.size} items)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Info Banner
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "📊 Export your saved words in CSV spreadsheet format (Excel / Google Sheets compatible) to study on other devices or apps.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // CSV Preview Box
                Text(
                    text = "CSV Preview / පූර්ව දර්ශනය:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(6.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = previewLines + if (favoriteEntries.size > 5) "\n... (${favoriteEntries.size - 5} more words)" else "",
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Share via External Apps Button (Primary)
                Button(
                    onClick = {
                        shareFavoritesCsv(context, csvContent, favoriteEntries.size)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("share_favorites_csv_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Share, contentDescription = "Share CSV")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Share via Apps (යවන්න / බෙදාගන්න)", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Save CSV File Button
                OutlinedButton(
                    onClick = {
                        saveFavoritesCsvFile(context, csvContent, favoriteEntries.size)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("save_favorites_csv_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Download, contentDescription = "Save CSV File")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save CSV File (ගොනුව සේව් කරන්න)")
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Copy CSV Text Button
                OutlinedButton(
                    onClick = {
                        clipboardManager.setText(AnnotatedString(csvContent))
                        Toast.makeText(context, "CSV copied to clipboard (${favoriteEntries.size} words)!", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("copy_favorites_csv_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.ContentCopy, contentDescription = "Copy CSV")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Copy CSV Text (පිටපත් කරන්න)")
                }
            }
        }
    }
}

private fun generateCsvText(entries: List<DictionaryEntry>): String {
    val sb = StringBuilder()
    sb.appendLine("Korean,Romanization,Sinhala,POS,Category,Example Korean,Example Sinhala,User Notes")
    entries.forEach { entry ->
        fun escape(str: String): String {
            val esc = str.replace("\"", "\"\"")
            return if (esc.contains(",") || esc.contains("\n") || esc.contains("\"")) {
                "\"$esc\""
            } else {
                esc
            }
        }
        sb.appendLine("${escape(entry.korean)},${escape(entry.romanization)},${escape(entry.sinhala)},${escape(entry.pos)},${escape(entry.category)},${escape(entry.exampleKorean)},${escape(entry.exampleSinhala)},${escape(entry.userNotes)}")
    }
    return sb.toString()
}

private fun shareFavoritesCsv(context: Context, csvText: String, count: Int) {
    try {
        val file = File(context.cacheDir, "Korean_Sinhala_Favorites.csv")
        file.writeText(csvText, Charsets.UTF_8)

        val uri: Uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Exported Korean-Sinhala Favorites ($count words)")
            putExtra(Intent.EXTRA_TEXT, "Exported list of $count favorite Korean words with Sinhala translations.")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share Favorites CSV..."))
    } catch (e: Exception) {
        val textIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Exported Korean Favorites")
            putExtra(Intent.EXTRA_TEXT, csvText)
        }
        context.startActivity(Intent.createChooser(textIntent, "Share Favorites Text..."))
    }
}

private fun saveFavoritesCsvFile(context: Context, csvText: String, count: Int) {
    try {
        val docsDir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) ?: context.filesDir
        val file = File(docsDir, "Korean_Sinhala_Favorites.csv")
        file.writeText(csvText, Charsets.UTF_8)
        Toast.makeText(context, "Saved to ${file.name} (${count} words)!", Toast.LENGTH_LONG).show()
    } catch (e: Exception) {
        Toast.makeText(context, "Could not save file: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
    }
}
