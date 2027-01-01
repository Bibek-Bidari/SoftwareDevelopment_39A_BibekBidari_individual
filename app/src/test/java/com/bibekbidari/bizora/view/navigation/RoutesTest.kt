package com.bibekbidari.bizora.view.navigation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RoutesTest {
    @Test
    fun bottomNavTabs_containsFiveExpectedTabs() {
        assertEquals(5, BottomNavTab.entries.size)
        assertEquals(
            listOf("Home", "POS", "Invoices", "Inventory", "More"),
            BottomNavTab.entries.map { it.label },
        )
    }

    @Test
    fun isTopLevelRoute_matchesMainTabsAndExcludesSecondaryRoutes() {
        assertTrue(BottomNavTab.isTopLevelRoute(DashboardRoute::class.qualifiedName))
        assertTrue(BottomNavTab.isTopLevelRoute(SalesPosRoute::class.qualifiedName))
        assertTrue(BottomNavTab.isTopLevelRoute(MoreRoute::class.qualifiedName))

        assertFalse(BottomNavTab.isTopLevelRoute(LoginRoute::class.qualifiedName))
        assertFalse(BottomNavTab.isTopLevelRoute(ProductsRoute::class.qualifiedName))
        assertFalse(BottomNavTab.isTopLevelRoute(null))
        assertFalse(BottomNavTab.isTopLevelRoute(""))
    }
}
