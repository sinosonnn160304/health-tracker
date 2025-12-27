package com.example.healthtracker.ui.component.activity

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsBike
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityCard(
    activity: ActivityRecord,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDeleteDialog by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp,
                shape = MaterialTheme.shapes.medium
            ),
        onClick = onEdit,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(MaterialTheme.shapes.small)
                            .background(
                                when (activity.activityType.lowercase()) {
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
                            imageVector = when (activity.activityType.lowercase()) {
                                "gym" -> Icons.Default.FitnessCenter
                                "running" -> Icons.AutoMirrored.Filled.DirectionsRun
                                "yoga" -> Icons.Default.Spa
                                "cycling" -> Icons.AutoMirrored.Filled.DirectionsBike
                                "swimming" -> Icons.Default.Pool
                                "walking" -> Icons.AutoMirrored.Filled.DirectionsWalk
                                "badminton" -> Icons.Default.SportsTennis
                                "football" -> Icons.Default.SportsSoccer
                                "basketball" -> Icons.Default.SportsBasketball
                                "dance" -> Icons.Default.MusicNote
                                else -> Icons.Default.SportsScore
                            },
                            contentDescription = activity.activityType,
                            tint = when (activity.activityType.lowercase()) {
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
                            },
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = activity.activityType,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = activity.activityName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ActivityBadge(
                        label = "Time",
                        value = "${activity.durationMinutes}m",
                        color = Color(0xFF2196F3)
                    )
                    ActivityBadge(
                        label = "Cal",
                        value = "${activity.caloriesBurned}",
                        color = Color(0xFFF44336)
                    )
                    ActivityBadge(
                        label = "Intensity",
                        value = activity.intensity,
                        color = when (activity.intensity.lowercase()) {
                            "high" -> Color(0xFFD32F2F)
                            "medium" -> Color(0xFFF57C00)
                            else -> Color(0xFF388E3C)
                        }
                    )
                }
            }

            IconButton(
                onClick = { showDeleteDialog = true },
                modifier = Modifier.align(Alignment.Top),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color(0xFFFFEBEE),
                    contentColor = Color(0xFFF44336)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = {
                Text(
                    "Delete Activity?",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Text("Are you sure you want to delete '${activity.activityName}'?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete()
                        showDeleteDialog = false
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = Color(0xFFF44336)
                    )
                ) {
                    Text("Delete", fontWeight = FontWeight.Medium)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDeleteDialog = false },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Text("Cancel", fontWeight = FontWeight.Medium)
                }
            }
        )
    }
}

@Composable
private fun ActivityBadge(
    label: String,
    value: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
