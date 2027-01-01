package com.bibekbidari.bizora.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bibekbidari.bizora.view.components.BizoraTopBar
import com.bibekbidari.bizora.view.components.EmptyState
import com.bibekbidari.bizora.view.components.SectionHeader

@Composable
fun DashboardShellScreen(
    onOpenPos: () -> Unit,
    onOpenProducts: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        BizoraTopBar(
            title = "Executive Dashboard",
            subtitle = "Bizora Business Workspace",
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            SectionHeader(
                title = "Workspace Overview",
                subtitle = "Live metrics connect in Sprints 2–4",
                actionLabel = "Products",
                onActionClick = onOpenProducts,
            )
            Spacer(modifier = Modifier.height(16.dp))
            EmptyState(
                title = "Dashboard Ready",
                message = "Sign in or connect Firebase in Sprint 2 to view live sales, stock, and purchase summaries.",
                icon = Icons.Rounded.Dashboard,
                actionLabel = "Open POS Shell",
                onAction = onOpenPos,
            )
        }
    }
}

@Composable
fun SalesPosShellScreen(onOpenInvoices: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        BizoraTopBar(title = "Sales POS")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            EmptyState(
                title = "POS Terminal Ready",
                message = "Product picker, cart, VAT calculation, and checkout arrive in Sprint 3.",
                icon = Icons.Rounded.PointOfSale,
                actionLabel = "View Invoices",
                onAction = onOpenInvoices,
            )
        }
    }
}

@Composable
fun InvoicesShellScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        BizoraTopBar(title = "Invoices")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            EmptyState(
                title = "No Invoices Loaded",
                message = "Completed and held sales invoices will appear here once connected in Sprint 3.",
                icon = Icons.AutoMirrored.Rounded.ReceiptLong,
            )
        }
    }
}

@Composable
fun InventoryShellScreen(onOpenProducts: () -> Unit) {
    var selectedSection by rememberSaveable { mutableStateOf("Stock") }

    Column(modifier = Modifier.fillMaxSize()) {
        BizoraTopBar(title = "Inventory & Products")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("Stock", "Products").forEach { tab ->
                FilterChip(
                    selected = selectedSection == tab,
                    onClick = { selectedSection = tab },
                    label = { Text(tab) },
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            EmptyState(
                title = if (selectedSection == "Stock") "Inventory Monitor Ready" else "Product Catalog Ready",
                message = if (selectedSection == "Stock") {
                    "Stock levels, low-stock alerts, and reorder updates connect in Sprint 3."
                } else {
                    "Product search, category filters, and SKU management connect in Sprint 3."
                },
                icon = Icons.Rounded.Inventory2,
                actionLabel = "Open Products Screen",
                onAction = onOpenProducts,
            )
        }
    }
}
