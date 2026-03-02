package com.sowlab.assignment.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun AssignmentTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = PrimaryBlue
        ),
        content = content
    )
}