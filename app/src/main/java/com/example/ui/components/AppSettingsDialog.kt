package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.AppTheme

import androidx.compose.material.icons.filled.Email

import androidx.compose.material.icons.filled.CloudDownload

@Composable
fun AppSettingsDialog(
    currentTheme: AppTheme,
    onThemeSelected: (AppTheme) -> Unit,
    onOpenProfile: () -> Unit,
    onOpenFeedback: (() -> Unit)? = null,
    onOpenOfflineManager: (() -> Unit)? = null,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .testTag("app_settings_dialog"),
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
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "⚙️ App Settings (සැකසුම්)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Theme Selection Title
                Text(
                    text = "App Theme / තේමාව",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Theme Option Cards
                ThemeOptionCard(
                    theme = AppTheme.LIGHT,
                    title = "☀️ Light Mode (ආලෝක තේමාව)",
                    subtitle = AppTheme.LIGHT.description,
                    icon = Icons.Default.LightMode,
                    isSelected = currentTheme == AppTheme.LIGHT,
                    onSelect = { onThemeSelected(AppTheme.LIGHT) }
                )

                Spacer(modifier = Modifier.height(8.dp))

                ThemeOptionCard(
                    theme = AppTheme.DARK,
                    title = "🌙 Dark Mode (අඳුරු තේමාව)",
                    subtitle = AppTheme.DARK.description,
                    icon = Icons.Default.DarkMode,
                    isSelected = currentTheme == AppTheme.DARK,
                    onSelect = { onThemeSelected(AppTheme.DARK) }
                )

                Spacer(modifier = Modifier.height(8.dp))

                ThemeOptionCard(
                    theme = AppTheme.SYSTEM,
                    title = "📱 System Default (ජංගම දුරකථන සැකසුම)",
                    subtitle = AppTheme.SYSTEM.description,
                    icon = Icons.Default.PhoneAndroid,
                    isSelected = currentTheme == AppTheme.SYSTEM,
                    onSelect = { onThemeSelected(AppTheme.SYSTEM) }
                )

                Spacer(modifier = Modifier.height(20.dp))

                // User Profile Quick Link
                OutlinedButton(
                    onClick = {
                        onDismiss()
                        onOpenProfile()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("open_profile_from_settings_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Badge, contentDescription = "Profile")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Edit Personal Details (මගේ තොරතුරු)")
                }

                if (onOpenOfflineManager != null) {
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedButton(
                        onClick = {
                            onDismiss()
                            onOpenOfflineManager()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_offline_manager_from_settings_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.CloudDownload, contentDescription = "Offline Manager")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("📥 Offline Download Manager (නොබැඳි දත්ත)")
                    }
                }

                if (onOpenFeedback != null) {
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedButton(
                        onClick = {
                            onDismiss()
                            onOpenFeedback()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_feedback_from_settings_btn"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Email, contentDescription = "Feedback")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("✉️ Ask Questions & Report / යොමු කරන්න")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("close_settings_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Done / තහවුරු කරන්න", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun ThemeOptionCard(
    theme: AppTheme,
    title: String,
    subtitle: String,
    icon: ImageVector,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    val borderColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
    val containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable { onSelect() }
            .testTag("theme_option_${theme.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(8.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp
                )
            }

            RadioButton(
                selected = isSelected,
                onClick = onSelect
            )
        }
    }
}
