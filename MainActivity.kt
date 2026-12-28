package com.ioslauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.ioslauncher.data.AppRepository
import com.ioslauncher.ui.HomeScreen
import com.ioslauncher.ui.SettingsScreen
import com.ioslauncher.ui.LauncherSettings

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = AppRepository(this)
        val installedApps = repository.loadInstalledApps()

        setContent {
            var showSettings by remember { mutableStateOf(false) }
            var settings by remember { mutableStateOf(LauncherSettings()) }

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color(0xFF0A0A0F)
            ) {
                if (showSettings) {
                    SettingsScreen(
                        settings = settings,
                        onSettingsChange = { settings = it },
                        onClose = { showSettings = false }
                    )
                } else {
                    HomeScreen(
                        apps = installedApps,
                        settings = settings,
                        onLaunchApp = { packageName -> repository.launchApp(packageName) },
                        onOpenSettings = { showSettings = true }
                    )
                }
            }
        }
    }
}
