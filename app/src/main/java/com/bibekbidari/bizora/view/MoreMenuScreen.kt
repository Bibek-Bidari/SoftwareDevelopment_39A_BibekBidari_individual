package com.bibekbidari.bizora.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.bibekbidari.bizora.model.Role
import com.bibekbidari.bizora.utils.Permissions
import com.bibekbidari.bizora.view.components.BizoraButton
import com.bibekbidari.bizora.view.components.BizoraButtonVariant
import com.bibekbidari.bizora.view.components.BizoraTopBar
import com.bibekbidari.bizora.view.components.ConfirmDialog
import com.bibekbidari.bizora.view.components.EmptyState
import com.bibekbidari.bizora.view.components.StatusChip
import com.bibekbidari.bizora.view.components.StatusTone

private data class MoreMenuItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit,
)

@Composable
fun MoreMenuScreen(
    currentRole: Role,
    onOpenPurchases: () -> Unit,
    onOpenProducts: () -> Unit,
    onOpenTeam: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenBusiness: () -> Unit,
    onOpenProfile: () -> Unit,
    onLogout: () -> Unit,
) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    val items = buildList {
        add(MoreMenuItem("Purchases", "Supplier bills & attachments", Icons.Rounded.ShoppingBag, onOpenPurchases))
        add(MoreMenuItem("Products", "Catalog, SKUs & pricing", Icons.Rounded.Category, onOpenProducts))
        if (Permissions.canManageTeam(currentRole)) {
            add(MoreMenuItem("Team Management", "Manage staff & accountant accounts", Icons.Rounded.Group, onOpenTeam))
        }
        add(MoreMenuItem("Reports", "Sales, VAT, valuation & profit", Icons.Rounded.Assessment, onOpenReports))
        add(MoreMenuItem("Business & Branches", "Registered details & tax setup", Icons.Rounded.Business, onOpenBusiness))
        add(MoreMenuItem("Profile & Settings", "Account details, avatar & password", Icons.Rounded.Badge, onOpenProfile))
    }

    Column(modifier = Modifier.fillMaxSize()) {
        BizoraTopBar(
            title = "More",
            actions = {
                StatusChip(
                    label = currentRole.displayLabel,
                    tone = StatusTone.Info,
                    modifier = Modifier.padding(end = 12.dp),
                )
            },
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(items) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = item.onClick),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 14.dp),
                        ) {
                            Text(text = item.title, style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(6.dp))
                BizoraButton(
                    text = "Sign Out",
                    onClick = { showLogoutDialog = true },
                    variant = BizoraButtonVariant.Outline,
                    fillWidth = true,
                )
            }
        }
    }

    if (showLogoutDialog) {
        ConfirmDialog(
            title = "Sign Out?",
            message = "You will return to the Bizora sign-in screen.",
            confirmLabel = "Sign Out",
            onConfirm = {
                showLogoutDialog = false
                onLogout()
            },
            onDismiss = { showLogoutDialog = false },
            isDestructive = true,
        )
    }
}

@Composable
fun SecondaryModuleShellScreen(
    title: String,
    description: String,
    onBack: () -> Unit,
    icon: ImageVector = Icons.Rounded.Category,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        BizoraTopBar(title = title, onBackClick = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            EmptyState(
                title = title,
                message = description,
                icon = icon,
                actionLabel = "Go Back",
                onAction = onBack,
            )
        }
    }
}
