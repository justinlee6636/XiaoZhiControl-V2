package com.justinlee.xiaozhicontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SignalCellularAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.justinlee.xiaozhicontrol.ui.screens.ChatScreen
import com.justinlee.xiaozhicontrol.ui.screens.ControlsScreen
import com.justinlee.xiaozhicontrol.ui.screens.SettingsScreen
import com.justinlee.xiaozhicontrol.ui.screens.StatusScreen
import com.justinlee.xiaozhicontrol.ui.theme.XiaoZhiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Respect system bars / safe areas
        setContent {
            XiaoZhiTheme {
                XiaoZhiApp()
            }
        }
    }
}

private sealed class Screen(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Chat : Screen("chat", "AI Chat", Icons.Default.Chat)
    data object Controls : Screen("controls", "Controls", Icons.Default.Gamepad)
    data object Status : Screen("status", "Status", Icons.Default.SignalCellularAlt)
    data object Settings : Screen("settings", "Settings", Icons.Default.Settings)
}

private val bottomNavItems = listOf(
    Screen.Chat,
    Screen.Controls,
    Screen.Status,
    Screen.Settings
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun XiaoZhiApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        // Content window insets are handled automatically by Scaffold + enableEdgeToEdge
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (currentDestination?.route) {
                            Screen.Chat.route -> "AI Chat"
                            Screen.Controls.route -> "Robot Controls"
                            Screen.Status.route -> "Status & Info"
                            Screen.Settings.route -> "Settings"
                            else -> "XiaoZhi Control"
                        }
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { screen ->
                    val selected = currentDestination?.hierarchy?.any {
                        it.route == screen.route
                    } == true
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        // innerPadding already accounts for top status bar, top app bar,
        // bottom navigation bar and system navigation bar (safe areas).
        NavHost(
            navController = navController,
            startDestination = Screen.Chat.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(Screen.Chat.route) {
                ChatScreen(modifier = Modifier.fillMaxSize())
            }
            composable(Screen.Controls.route) {
                ControlsScreen(modifier = Modifier.fillMaxSize())
            }
            composable(Screen.Status.route) {
                StatusScreen(modifier = Modifier.fillMaxSize())
            }
            composable(Screen.Settings.route) {
                SettingsScreen(modifier = Modifier.fillMaxSize())
            }
        }
    }
}
