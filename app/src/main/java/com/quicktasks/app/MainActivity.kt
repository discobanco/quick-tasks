package com.quicktasks.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.quicktasks.app.ui.QuickTasksApp
import com.quicktasks.app.ui.theme.QuickTasksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuickTasksTheme {
                QuickTasksApp()
            }
        }
    }
}
