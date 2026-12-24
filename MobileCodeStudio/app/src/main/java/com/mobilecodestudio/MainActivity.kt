package com.mobilecodestudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.mobilecodestudio.ui.components.IdeTopBar
import com.mobilecodestudio.ui.navigation.Destination
import com.mobilecodestudio.ui.screens.EditorScreen
import com.mobilecodestudio.ui.screens.ProjectsScreen
import com.mobilecodestudio.ui.screens.SettingsScreen
import com.mobilecodestudio.ui.theme.MobileCodeStudioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MobileCodeStudioTheme {
                MobileCodeStudioApp()
            }
        }
    }
}

@Composable
private fun MobileCodeStudioApp() {
    var currentDestination by rememberSaveable { mutableStateOf(Destination.Projects) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            IdeTopBar(title = currentDestination.label)
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                Destination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentDestination == destination,
                        onClick = { currentDestination = destination },
                        icon = {
                            Icon(
                                imageVector = destination.icon,
                                contentDescription = destination.label
                            )
                        },
                        label = { Text(text = destination.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (currentDestination) {
            Destination.Projects -> ProjectsScreen(
                onCreateProjectClick = { currentDestination = Destination.Editor },
                modifier = contentModifier
            )
            Destination.Editor -> EditorScreen(modifier = contentModifier)
            Destination.Settings -> SettingsScreen(modifier = contentModifier)
        }
    }
}
