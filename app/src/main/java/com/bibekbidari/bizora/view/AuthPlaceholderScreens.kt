package com.bibekbidari.bizora.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LockReset
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bibekbidari.bizora.view.components.BizoraButton
import com.bibekbidari.bizora.view.components.BizoraButtonVariant
import com.bibekbidari.bizora.view.components.BizoraTopBar
import com.bibekbidari.bizora.view.components.BrandLogo
import com.bibekbidari.bizora.view.components.EmptyState

@Composable
fun LoginShellScreen(
    onOpenRegister: () -> Unit,
    onOpenForgotPassword: () -> Unit,
    onPreviewMainShell: () -> Unit,
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            BrandLogo(
                subtitle = "Sign in to your business workspace",
                markSize = 56.dp,
                horizontal = false,
            )
            Spacer(modifier = Modifier.height(24.dp))
            BizoraButton(
                text = "Preview Workspace Shell",
                onClick = onPreviewMainShell,
                fillWidth = true,
            )
            Spacer(modifier = Modifier.height(12.dp))
            BizoraButton(
                text = "Register New Business",
                onClick = onOpenRegister,
                variant = BizoraButtonVariant.Outline,
                fillWidth = true,
            )
            Spacer(modifier = Modifier.height(8.dp))
            BizoraButton(
                text = "Forgot Password?",
                onClick = onOpenForgotPassword,
                variant = BizoraButtonVariant.Ghost,
            )
        }
    }
}

@Composable
fun RegisterShellScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            BizoraTopBar(
                title = "Register Business",
                subtitle = "4-Step Onboarding Setup",
                onBackClick = onBack,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
        ) {
            EmptyState(
                title = "Business Onboarding Ready",
                message = "4-step registration wizard (Business, Owner, Tax, Preferences) will connect in Sprint 2.",
                icon = Icons.Rounded.Storefront,
                actionLabel = "Back to Sign In",
                onAction = onBack,
            )
        }
    }
}

@Composable
fun ForgotPasswordShellScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            BizoraTopBar(
                title = "Reset Password",
                onBackClick = onBack,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
        ) {
            EmptyState(
                title = "Password Reset",
                message = "Email password reset connects with Firebase Auth in Sprint 2.",
                icon = Icons.Rounded.LockReset,
                actionLabel = "Back to Sign In",
                onAction = onBack,
            )
        }
    }
}
