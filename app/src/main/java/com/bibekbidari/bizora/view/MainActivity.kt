package com.bibekbidari.bizora.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bibekbidari.bizora.ui.theme.BizoraTheme
import com.bibekbidari.bizora.view.navigation.BizoraNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BizoraTheme {
                BizoraNavHost()
            }
        }
    }
}
