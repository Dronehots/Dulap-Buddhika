package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

enum class FeedbackCategory(val label: String, val sinhalaLabel: String) {
    QUESTION("Ask Question", "ප්‍රශ්නයක් අසන්න"),
    REQUEST("Request Word/Feature", "වචනයක් / විශේෂාංගයක් ඉල්ලන්න"),
    BUG("Report Issue/Error", "දෝෂයක් වාර්තා කරන්න")
}

@Composable
fun FeedbackDialog(
    userProfile: UserProfileData?,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val targetEmail = "nmdbuddhika@gmail.com"

    var category by remember { mutableStateOf(FeedbackCategory.QUESTION) }
    var subject by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var senderName by remember { mutableStateOf(userProfile?.name ?: "") }
    var senderEmail by remember { mutableStateOf(userProfile?.email ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .testTag("feedback_dialog"),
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
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = "Email",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "✉️ Ask & Report Request",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "ප්‍රශ්න සහ විශේෂාංග ඉල්ලීම්",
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

                // Target Email Badge Card
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Recipient Email / ලබන්නා:",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                            Text(
                                text = targetEmail,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = {
                                clipboardManager.setText(AnnotatedString(targetEmail))
                                Toast.makeText(context, "Email copied to clipboard!", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.testTag("copy_email_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Copy Email",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Select Category Chips
                Text(
                    text = "Request Type / වර්ගය:",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FeedbackCategory.values().forEach { item ->
                        val isSelected = category == item
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { category = item }
                                .testTag("feedback_cat_${item.name.lowercase()}")
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                val icon = when (item) {
                                    FeedbackCategory.QUESTION -> Icons.Default.Help
                                    FeedbackCategory.REQUEST -> Icons.Default.Lightbulb
                                    FeedbackCategory.BUG -> Icons.Default.BugReport
                                }
                                Icon(
                                    imageVector = icon,
                                    contentDescription = item.label,
                                    tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.sinhalaLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Subject Line Field
                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text("Subject / මාතෘකාව") },
                    placeholder = { Text(when (category) {
                        FeedbackCategory.QUESTION -> "e.g. How to pronounce TOPIK grammar?"
                        FeedbackCategory.REQUEST -> "e.g. Please add medical vocabulary words"
                        FeedbackCategory.BUG -> "e.g. Pronunciation sound is quiet"
                    }) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("feedback_subject_input"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Message Body Field
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Questions / Requests / Details (විස්තර)") },
                    placeholder = { Text("Type your question, word request, or issue report here...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .testTag("feedback_message_input"),
                    maxLines = 5
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = senderName,
                        onValueChange = { senderName = it },
                        label = { Text("Your Name") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("feedback_sender_name"),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = senderEmail,
                        onValueChange = { senderEmail = it },
                        label = { Text("Your Email") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("feedback_sender_email"),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Send Email Action Button
                Button(
                    onClick = {
                        val finalSubject = if (subject.isNotBlank()) {
                            "[${category.label}] $subject"
                        } else {
                            "[${category.label}] Sinhala Korean Dictionary Feedback"
                        }

                        val bodyText = buildString {
                            appendLine("Category: ${category.label} (${category.sinhalaLabel})")
                            appendLine("From: ${senderName.ifBlank { "App User" }} (${senderEmail.ifBlank { "No email specified" }})")
                            appendLine("--- Message / Request ---")
                            appendLine(message.ifBlank { "(No message detailed)" })
                            appendLine()
                            appendLine("--- App Info ---")
                            appendLine("App: Sinhala Korean Dictionary & EPS-TOPIK")
                            appendLine("Device: Android OS")
                        }

                        sendEmail(context, targetEmail, finalSubject, bodyText)
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("send_email_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Send, contentDescription = "Send Email")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Send via Email (ඊමේල් මගින් යවන්න)", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

private fun sendEmail(context: Context, toEmail: String, subject: String, body: String) {
    try {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$toEmail")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(toEmail))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        val chooser = Intent.createChooser(intent, "Send Email via...")
        context.startActivity(chooser)
    } catch (e: Exception) {
        Toast.makeText(context, "Could not launch email app. Email address copied!", Toast.LENGTH_LONG).show()
    }
}
