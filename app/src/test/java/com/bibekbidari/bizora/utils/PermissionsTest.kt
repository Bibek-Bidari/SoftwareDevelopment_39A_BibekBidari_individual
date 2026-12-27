package com.bibekbidari.bizora.utils

import com.bibekbidari.bizora.model.Role
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PermissionsTest {
    @Test
    fun productAndStockPermissions_followRbacMatrix() {
        assertTrue(Permissions.canCreateOrEditProduct(Role.OWNER))
        assertTrue(Permissions.canCreateOrEditProduct(Role.ACCOUNTANT))
        assertFalse(Permissions.canCreateOrEditProduct(Role.STAFF))

        assertTrue(Permissions.canDeleteProduct(Role.OWNER))
        assertFalse(Permissions.canDeleteProduct(Role.ACCOUNTANT))
        assertFalse(Permissions.canDeleteProduct(Role.STAFF))

        assertTrue(Permissions.canAdjustStock(Role.ACCOUNTANT))
        assertFalse(Permissions.canAdjustStock(Role.STAFF))
    }

    @Test
    fun invoiceAndPurchaseOwnershipRules_enforcedForStaff() {
        assertTrue(Permissions.canUpdateInvoicePayment(Role.STAFF, "u1", "u1"))
        assertFalse(Permissions.canUpdateInvoicePayment(Role.STAFF, "u1", "u2"))
        assertTrue(Permissions.canUpdateInvoicePayment(Role.ACCOUNTANT, "u2", "u1"))

        assertTrue(Permissions.canDeleteInvoice(Role.OWNER, "o1", "u1", "Completed"))
        assertTrue(Permissions.canDeleteInvoice(Role.STAFF, "u1", "u1", "Held"))
        assertFalse(Permissions.canDeleteInvoice(Role.STAFF, "u1", "u1", "Completed"))

        assertTrue(Permissions.canDeletePurchase(Role.OWNER, "o1", "u1", "Paid"))
        assertTrue(Permissions.canDeletePurchase(Role.STAFF, "u1", "u1", "Unpaid"))
        assertFalse(Permissions.canDeletePurchase(Role.STAFF, "u1", "u1", "Paid"))
    }

    @Test
    fun avatarAndTeamRules_enforced() {
        assertTrue(Permissions.canManageTeam(Role.OWNER))
        assertFalse(Permissions.canManageTeam(Role.ACCOUNTANT))
        assertFalse(Permissions.canManageTeam(Role.STAFF))

        assertTrue(Permissions.canRemoveOwnAvatar(Role.OWNER))
        assertFalse(Permissions.canRemoveOwnAvatar(Role.ACCOUNTANT))
        assertTrue(Permissions.isAvatarMandatory(Role.STAFF))
        assertFalse(Permissions.isAvatarMandatory(Role.OWNER))
    }
}
