package com.mobilecodestudio.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val label: String,
    val icon: ImageVector
) {
    Projects("Projects", Icons.Default.Home),
    Editor("Editor", Icons.Default.Edit),
    Settings("Settings", Icons.Default.Settings)
}
