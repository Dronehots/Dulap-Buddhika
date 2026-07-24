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
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Save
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

data class UserProfileData(
    val name: String = "N.M.D.B Narasingha",
    val email: String = "nmdbuddhika@gmail.com",
    val phone: String = "+94714990050",
    val targetLevel: String = "EPS TOPIK Level 3",
    val workplace: String = "Seoul Lanka Language Center",
    val notes: String = "Location: Hingurakgoda, Sri Lanka. Studying Korean for EPS-TOPIK Level 3."
)

@Composable
fun UserProfileDialog(
    profileData: UserProfileData,
    onDismiss: () -> Unit,
    onSaveProfile: (UserProfileData) -> Unit
) {
    var name by remember { mutableStateOf(profileData.name) }
    var email by remember { mutableStateOf(profileData.email) }
    var phone by remember { mutableStateOf(profileData.phone) }
    var targetLevel by remember { mutableStateOf(profileData.targetLevel) }
    var workplace by remember { mutableStateOf(profileData.workplace) }
    var notes by remember { mutableStateOf(profileData.notes) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .testTag("user_profile_dialog"),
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
                    Icon(
                        imageVector = Icons.Default.Badge,
                        contentDescription = "Profile",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "👤 Personal Details (මගේ තොරතුරු)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name / නම") },
                    placeholder = { Text("e.g. Buddhika") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_profile_name"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address / විද්‍යුත් තැපෑල") },
                    placeholder = { Text("e.g. nmdbuddhika@gmail.com") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_profile_email"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Telephone Number / දුරකථන අංකය") },
                    placeholder = { Text("e.g. +94714990050") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_profile_phone"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = targetLevel,
                    onValueChange = { targetLevel = it },
                    label = { Text("Target Goal / EPS-TOPIK මට්ටම") },
                    placeholder = { Text("e.g. EPS TOPIK Level 3") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_profile_level"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = workplace,
                    onValueChange = { workplace = it },
                    label = { Text("Study Center / Workplace / ආයතනය") },
                    placeholder = { Text("e.g. Seoul Lanka Language Center") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_profile_workplace"),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Personal Study Notes & Location / වෙනත් තොරතුරු") },
                    placeholder = { Text("Add location or study notes...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_profile_notes"),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        onSaveProfile(UserProfileData(name, email, phone, targetLevel, workplace, notes))
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("save_profile_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Save, contentDescription = "Save")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save My Personal Details", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
