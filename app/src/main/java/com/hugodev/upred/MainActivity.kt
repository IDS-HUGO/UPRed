package com.hugodev.upred

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.hugodev.upred.navigation.NavigationGraph
import com.hugodev.upred.ui.theme.UPRedTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UPRedTheme {
                val navController = rememberNavController()
                val application = application as UPRedApplication
                NavigationGraph(
                    navController = navController,
                    application = application
                )
            }
        }
    }
}