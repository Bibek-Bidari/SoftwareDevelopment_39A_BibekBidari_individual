package com.bibekbidari.bizora.view.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.bibekbidari.bizora.model.Role
import com.bibekbidari.bizora.view.DashboardShellScreen
import com.bibekbidari.bizora.view.ForgotPasswordShellScreen
import com.bibekbidari.bizora.view.InventoryShellScreen
import com.bibekbidari.bizora.view.InvoicesShellScreen
import com.bibekbidari.bizora.view.LoginShellScreen
import com.bibekbidari.bizora.view.MoreMenuScreen
import com.bibekbidari.bizora.view.RegisterShellScreen
import com.bibekbidari.bizora.view.SalesPosShellScreen
import com.bibekbidari.bizora.view.SecondaryModuleShellScreen

@Composable
fun BizoraNavHost(
    currentRole: Role = Role.OWNER,
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val showBottomBar = BottomNavTab.isTopLevelRoute(currentDestination?.route)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar) {
                BizoraBottomNavBar(
                    currentDestination = currentDestination,
                    onSelectTab = { tab ->
                        navController.navigate(tab.route) {
                            popUpTo(DashboardRoute) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = LoginRoute,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            composable<LoginRoute> {
                LoginShellScreen(
                    onOpenRegister = { navController.navigate(RegisterRoute) },
                    onOpenForgotPassword = { navController.navigate(ForgotPasswordRoute) },
                    onPreviewMainShell = {
                        navController.navigate(DashboardRoute) {
                            popUpTo<LoginRoute> { inclusive = true }
                        }
                    },
                )
            }

            composable<RegisterRoute> {
                RegisterShellScreen(onBack = { navController.popBackStack() })
            }

            composable<ForgotPasswordRoute> {
                ForgotPasswordShellScreen(onBack = { navController.popBackStack() })
            }

            composable<DashboardRoute> {
                DashboardShellScreen(
                    onOpenPos = {
                        navController.navigate(SalesPosRoute) {
                            popUpTo(DashboardRoute) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onOpenProducts = { navController.navigate(ProductsRoute) },
                )
            }

            composable<SalesPosRoute> {
                SalesPosShellScreen(
                    onOpenInvoices = {
                        navController.navigate(InvoicesRoute) {
                            popUpTo(DashboardRoute) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }

            composable<InvoicesRoute> {
                InvoicesShellScreen()
            }

            composable<InventoryRoute> {
                InventoryShellScreen(
                    onOpenProducts = { navController.navigate(ProductsRoute) },
                )
            }

            composable<MoreRoute> {
                MoreMenuScreen(
                    currentRole = currentRole,
                    onOpenPurchases = { navController.navigate(PurchasesRoute) },
                    onOpenProducts = { navController.navigate(ProductsRoute) },
                    onOpenTeam = { navController.navigate(TeamRoute) },
                    onOpenReports = { navController.navigate(ReportsRoute) },
                    onOpenBusiness = { navController.navigate(BusinessProfileRoute) },
                    onOpenProfile = { navController.navigate(ProfileRoute) },
                    onLogout = {
                        navController.navigate(LoginRoute) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                )
            }

            composable<ProductsRoute> {
                SecondaryModuleShellScreen(
                    title = "Products",
                    description = "Product catalog, SKU validation, and image uploads connect in Sprint 3.",
                    icon = Icons.Rounded.Category,
                    onBack = { navController.popBackStack() },
                )
            }

            composable<PurchasesRoute> {
                SecondaryModuleShellScreen(
                    title = "Purchases",
                    description = "Supplier purchase bills and PDF attachments connect in Sprint 4.",
                    icon = Icons.Rounded.ShoppingBag,
                    onBack = { navController.popBackStack() },
                )
            }

            composable<TeamRoute> {
                SecondaryModuleShellScreen(
                    title = "Team Management",
                    description = "Owner-only staff and accountant account management connects in Sprint 4.",
                    icon = Icons.Rounded.Group,
                    onBack = { navController.popBackStack() },
                )
            }

            composable<ReportsRoute> {
                SecondaryModuleShellScreen(
                    title = "Reports",
                    description = "Sales, VAT, stock valuation, and profit reports connect in Sprint 4.",
                    icon = Icons.Rounded.Assessment,
                    onBack = { navController.popBackStack() },
                )
            }

            composable<BusinessProfileRoute> {
                SecondaryModuleShellScreen(
                    title = "Business & Branches",
                    description = "Registered business profile, tax setup, and branches connect in Sprint 2.",
                    icon = Icons.Rounded.Business,
                    onBack = { navController.popBackStack() },
                )
            }

            composable<ProfileRoute> {
                SecondaryModuleShellScreen(
                    title = "Profile & Settings",
                    description = "Profile edit, password change, and avatar upload connect in Sprint 2.",
                    icon = Icons.Rounded.Badge,
                    onBack = { navController.popBackStack() },
                )
            }
        }
    }
}
