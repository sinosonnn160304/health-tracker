package com.example.healthtracker.ui.component.activity

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.healthtracker.model.ActivityRecord
import java.util.UUID
import java.time.LocalDate
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityInputDialog(
    activity: ActivityRecord? = null,
    onDismiss: () -> Unit,
    onSave: (ActivityRecord) -> Unit
) {
    var activityName by remember { mutableStateOf(activity?.activityName ?: "") }
    var selectedType by remember { mutableStateOf(activity?.activityType ?: "Gym") }
    var durationMinutes by remember { mutableStateOf(activity?.durationMinutes?.toString() ?: "") }
    var caloriesBurned by remember { mutableStateOf(activity?.caloriesBurned?.toString() ?: "") }
    var selectedIntensity by remember { mutableStateOf(activity?.intensity ?: "Medium") }
    var expandedType by remember { mutableStateOf(false) }
    var expandedIntensity by remember { mutableStateOf(false) }

    val activityTypes = listOf(
        "Gym",
        "Running",
        "Yoga",
        "Cycling",
        "Swimming",
        "Walking",
        "Badminton",
        "Football",
        "Basketball",
        "Dance"
    )

    val intensities = listOf("Low", "Medium", "High")

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(8.dp, MaterialTheme.shapes.large),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp)
            ) {

                Text(
                    text = if (activity == null) "Add Activity" else "Edit Activity",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    item {
                        OutlinedTextField(
                            value = activityName,
                            onValueChange = { activityName = it },
                            label = { Text("Activity Name") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                    }

                    item {
                        ExposedDropdownMenuBox(
                            expanded = expandedType,
                            onExpandedChange = { expandedType = !expandedType }
                        ) {
                            OutlinedTextField(
                                value = selectedType,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Activity Type") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expandedType)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor()
                            )

                            ExposedDropdownMenu(
                                expanded = expandedType,
                                onDismissRequest = { expandedType = false }
                            ) {
                                activityTypes.forEach { type ->
                                    DropdownMenuItem(
                                        text = {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(28.dp)
                                                        .clip(MaterialTheme.shapes.small)
                                                        .background(
                                                            when (type.lowercase()) {
                                                                "gym" -> Color(0xFFFFEBEE)
                                                                "running" -> Color(0xFFE8F5E8)
                                                                "yoga" -> Color(0xFFE3F2FD)
                                                                "cycling" -> Color(0xFFE0F2F1)
                                                                "swimming" -> Color(0xFFE1F5FE)
                                                                "walking" -> Color(0xFFF1F8E9)
                                                                "badminton" -> Color(0xFFFFFDE7)
                                                                "football" -> Color(0xFFEDE7F6)
                                                                "basketball" -> Color(0xFFFF9800)
                                                                "dance" -> Color(0xFFE91E63)
                                                                else -> Color(0xFFF3E5F5)
                                                            }
                                                        ),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Icon(
                                                        imageVector = when (type.lowercase()) {
                                                            "gym" -> Icons.Default.FitnessCenter
                                                            "running" -> Icons.Default.DirectionsRun
                                                            "yoga" -> Icons.Default.Spa
                                                            "cycling" -> Icons.Default.DirectionsBike
                                                            "swimming" -> Icons.Default.Pool
                                                            "walking" -> Icons.Default.DirectionsWalk
                                                            "badminton" -> Icons.Default.SportsTennis
                                                            "football" -> Icons.Default.SportsSoccer
                                                            "basketball" -> Icons.Default.SportsBasketball
                                                            "dance" -> Icons.Default.MusicNote
                                                            else -> Icons.Default.SportsScore
                                                        },
                                                        contentDescription = null,
                                                        modifier = Modifier.size(16.dp),
                                                        tint = when (type.lowercase()) {
                                                            "gym" -> Color(0xFFF44336)
                                                            "running" -> Color(0xFF4CAF50)
                                                            "yoga" -> Color(0xFF2196F3)
                                                            "cycling" -> Color(0xFF009688)
                                                            "swimming" -> Color(0xFF03A9F4)
                                                            "walking" -> Color(0xFF8BC34A)
                                                            "badminton" -> Color(0xFFFFC107)
                                                            "football" -> Color(0xFF673AB7)
                                                            "basketball" -> Color(0xFFFFF3E0)
                                                            "dance" -> Color(0xFFFCE4EC)
                                                            else -> Color(0xFF9C27B0)
                                                        }
                                                    )
                                                }

                                                Spacer(modifier = Modifier.width(12.dp))
                                                Text(type)
                                            }
                                        },
                                        onClick = {
                                            selectedType = type
                                            expandedType = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = durationMinutes,
                            onValueChange = {
                                if (it.isEmpty() || it.all(Char::isDigit)) durationMinutes = it
                            },
                            label = { Text("Duration (minutes)") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = caloriesBurned,
                            onValueChange = {
                                if (it.isEmpty() || it.all(Char::isDigit)) caloriesBurned = it
                            },
                            label = { Text("Calories Burned") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                    }

                    item {
                        ExposedDropdownMenuBox(
                            expanded = expandedIntensity,
                            onExpandedChange = { expandedIntensity = !expandedIntensity }
                        ) {
                            OutlinedTextField(
                                value = selectedIntensity,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Intensity") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expandedIntensity)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor()
                            )

                            ExposedDropdownMenu(
                                expanded = expandedIntensity,
                                onDismissRequest = { expandedIntensity = false }
                            ) {
                                intensities.forEach {
                                    DropdownMenuItem(
                                        text = { Text(it) },
                                        onClick = {
                                            selectedIntensity = it
                                            expandedIntensity = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    TextButton(
                        onClick = {
                            if (
                                activityName.isNotBlank() &&
                                durationMinutes.isNotBlank() &&
                                caloriesBurned.isNotBlank()
                            ) {
                                onSave(
                                    ActivityRecord(
                                        id = activity?.id ?: UUID.randomUUID().toString(),
                                        activityName = activityName,
                                        activityType = selectedType,
                                        durationMinutes = durationMinutes.toIntOrNull() ?: 0,
                                        caloriesBurned = caloriesBurned.toIntOrNull() ?: 0,
                                        intensity = selectedIntensity,
                                        date = activity?.date ?: LocalDate.now()
                                    )
                                )
                            }
                        },
                        enabled = activityName.isNotBlank() &&
                                durationMinutes.isNotBlank() &&
                                caloriesBurned.isNotBlank()
                    ) {
                        Text("Save", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
