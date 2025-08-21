package com.example.calmconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
// Import basic foundation components if Material ones cause issues without a theme
// import androidx.compose.foundation.layout.Box // Example
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface // This might still work, but its color source is gone
// import androidx.compose.material3.MaterialTheme // No longer used directly here
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // Import Color for a manual background
import androidx.navigation.compose.rememberNavController
import com.example.calmconnect.ui.navigation.AppNavGraph
import com.example.calmconnect.ui.screens.LandingPage
import com.example.calmconnect.ui.theme.CalmConnectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // CalmConnectTheme { ... } wrapper is removed
            CalmConnectTheme {
                val navController = rememberNavController()
                AppNavGraph(navController)
            }
        }
    }
}