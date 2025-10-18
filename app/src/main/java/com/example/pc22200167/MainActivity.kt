package com.example.pc22200167

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pc22200167.presentation.navigation.DrawerScaffold
import com.example.pc22200167.ui.theme.PC22200167Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PC22200167Theme {
                DrawerScaffold()
            }
        }
    }
}
