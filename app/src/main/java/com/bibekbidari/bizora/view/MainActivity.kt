package com.bibekbidari.bizora.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bibekbidari.bizora.ui.theme.BizoraTheme
import com.bibekbidari.bizora.view.components.BrandLogo
import com.bibekbidari.bizora.view.components.StatusChip
import com.bibekbidari.bizora.view.components.StatusTone

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BizoraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BizoraFoundationShell(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BizoraFoundationShell(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        BrandLogo(
            subtitle = "All-in-One Business Management Platform",
            markSize = 64.dp,
            horizontal = false,
        )
        Spacer(modifier = Modifier.height(16.dp))
        StatusChip(
            label = "Sprint 1 Foundation",
            tone = StatusTone.Info,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BizoraFoundationShellPreview() {
    BizoraTheme {
        BizoraFoundationShell()
    }
}
