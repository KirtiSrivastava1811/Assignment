package com.example.assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.assignment.ui.theme.auth.LoginScreen
import com.sowlab.assignment.ui.theme.AssignmentTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AssignmentTheme {
                LoginScreen()   // 👈 Show only ONE screen here
            }
        }
    }
}