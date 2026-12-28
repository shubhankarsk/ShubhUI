package com.ioslauncher.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class IslandMode { IDLE, COMPACT, EXPANDED }

@Composable
fun DynamicIsland(
    modifier: Modifier = Modifier,
    title: String = "Now Playing",
    subtitle: String = "Tap to expand"
) {
    var mode by remember { mutableStateOf(IslandMode.COMPACT) }

    Box(
        modifier = modifier
            .padding(top = 10.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(Color.Black)
            .clickable {
                mode = when (mode) {
                    IslandMode.IDLE -> IslandMode.COMPACT
                    IslandMode.COMPACT -> IslandMode.EXPANDED
                    IslandMode.EXPANDED -> IslandMode.COMPACT
                }
            }
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            )
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        when (mode) {
            IslandMode.IDLE -> {
                Spacer(modifier = Modifier.size(width = 96.dp, height = 14.dp))
            }
            IslandMode.COMPACT -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MusicNote,
                        contentDescription = null,
                        tint = Color(0xFF64D2FF),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = title,
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = null,
                        tint = Color(0xFF30D158),
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
            IslandMode.EXPANDED -> {
                Column(
                    modifier = Modifier.width(280.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MusicNote,
                                contentDescription = null,
                                tint = Color(0xFF64D2FF),
                                modifier = Modifier.size(22.dp)
                            )
                            Column {
                                Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                Text(subtitle, color = Color.LightGray, fontSize = 12.sp)
                            }
                        }
                        Text("iOS Mode", color = Color(0xFF64D2FF), fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
