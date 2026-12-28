package com.ioslauncher.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class LauncherSettings(
    val showDynamicIsland: Boolean = true,
    val iconScale: Float = 1.0f,
    val inwardAnimDurationMs: Int = 350
)

@Composable
fun SettingsScreen(
    settings: LauncherSettings,
    onSettingsChange: (LauncherSettings) -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F1016))
            .statusBarsPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Launcher Settings",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = onClose) {
                Text("Done", color = Color(0xFF0A84FF), fontSize = 16.sp)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1C1C24), RoundedCornerShape(18.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Dynamic Island", color = Color.White, fontSize = 16.sp)
                Switch(
                    checked = settings.showDynamicIsland,
                    onCheckedChange = {
                        onSettingsChange(settings.copy(showDynamicIsland = it))
                    }
                )
            }

            Column {
                Text(
                    text = "Icon Scale: ${"%.2f".format(settings.iconScale)}x",
                    color = Color.White,
                    fontSize = 14.sp
                )
                Slider(
                    value = settings.iconScale,
                    onValueChange = { onSettingsChange(settings.copy(iconScale = it)) },
                    valueRange = 0.8f..1.25f
                )
            }

            Column {
                Text(
                    text = "Inward Motion Duration: ${settings.inwardAnimDurationMs} ms",
                    color = Color.White,
                    fontSize = 14.sp
                )
                Slider(
                    value = settings.inwardAnimDurationMs.toFloat(),
                    onValueChange = {
                        onSettingsChange(settings.copy(inwardAnimDurationMs = it.toInt()))
                    },
                    valueRange = 180f..700f
                )
            }
        }
    }
}
