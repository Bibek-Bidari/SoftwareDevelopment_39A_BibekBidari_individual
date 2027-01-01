package com.bibekbidari.bizora.view.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

@Serializable
data object LoginRoute

@Serializable
data object RegisterRoute

@Serializable
data object ForgotPasswordRoute

@Serializable
data object DashboardRoute

@Serializable
data object SalesPosRoute

@Serializable
data object InvoicesRoute

@Serializable
data object InventoryRoute

@Serializable
data object MoreRoute

@Serializable
data object ProductsRoute

@Serializable
data object PurchasesRoute

@Serializable
data object TeamRoute

@Serializable
data object ReportsRoute

@Serializable
data object BusinessProfileRoute

@Serializable
data object ProfileRoute

enum class BottomNavTab(
    val label: String,
    val icon: ImageVector,
    val route: Any,
    val qualifiedName: String,
) {
    HOME(
        label = "Home",
        icon = Icons.Rounded.Home,
        route = DashboardRoute,
        qualifiedName = DashboardRoute::class.qualifiedName ?: "",
    ),
    POS(
        label = "POS",
        icon = Icons.Rounded.PointOfSale,
        route = SalesPosRoute,
        qualifiedName = SalesPosRoute::class.qualifiedName ?: "",
    ),
    INVOICES(
        label = "Invoices",
        icon = Icons.AutoMirrored.Rounded.ReceiptLong,
        route = InvoicesRoute,
        qualifiedName = InvoicesRoute::class.qualifiedName ?: "",
    ),
    INVENTORY(
        label = "Inventory",
        icon = Icons.Rounded.Inventory2,
        route = InventoryRoute,
        qualifiedName = InventoryRoute::class.qualifiedName ?: "",
    ),
    MORE(
        label = "More",
        icon = Icons.Rounded.Menu,
        route = MoreRoute,
        qualifiedName = MoreRoute::class.qualifiedName ?: "",
    );

    companion object {
        fun isTopLevelRoute(routeName: String?): Boolean {
            if (routeName.isNullOrBlank()) return false
            return entries.any { routeName.startsWith(it.qualifiedName) }
        }
    }
}
