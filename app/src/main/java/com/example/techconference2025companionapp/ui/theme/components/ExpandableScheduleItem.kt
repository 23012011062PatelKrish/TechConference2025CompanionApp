package com.example.techconference2025companionapp.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techconference2025companionapp.data.Session

/**
 * Custom Composable component for a single item in the conference schedule.
 * It implements the Progressive Disclosure pattern using animations for a smooth expansion/collapse effect.
 */
@Composable
fun ExpandableScheduleItem(session: Session, onToggleExpansion: () -> Unit) {
    // Animate color based on expansion state (UX refinement)
    val cardColor by animateColorAsState(
        targetValue = if (session.isExpanded) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
        label = "cardColorAnimation"
    )

    // Animate the rotation of the chevron icon
    val rotationAngle by animateFloatAsState(
        targetValue = if (session.isExpanded) 180f else 0f,
        label = "chevronRotation"
    )

    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleExpansion() }
            .animateContentSize() // Essential for smooth height transition
    ) {
        Column {
            // Visible Header (Always displayed)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Time (Bold and Primary Color, high visual hierarchy)
                Text(
                    text = session.time,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp
                    ),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.width(80.dp)
                )

                Spacer(Modifier.width(16.dp))

                // Title & Type
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = session.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = session.type,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Chevron icon with rotation animation
                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = if (session.isExpanded) "Collapse session details" else "Expand session details",
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(rotationAngle)
                )
            }

            // Expanded Content (Progressive Disclosure)
            AnimatedVisibility(
                visible = session.isExpanded,
                // Add smooth vertical expansion/shrink animation
                enter = expandVertically(expandFrom = Alignment.Top),
                exit = shrinkVertically(shrinkTowards = Alignment.Top)
            ) {
                Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Text(
                        text = "Speaker: ${session.speaker}",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = session.details,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    session.room?.let {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Room: $it",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}