package com.bibekbidari.bizora.utils

import com.bibekbidari.bizora.model.Role

/**
 * Centralized Role-Based Access Control (RBAC) rules matching Bizora web policies.
 * Enforced in Compose UI and mirrored in Cloud Firestore Security Rules.
 */
object Permissions {
    fun canManageTeam(role: Role): Boolean = role == Role.OWNER

    fun canCreateOrEditProduct(role: Role): Boolean =
        role == Role.OWNER || role == Role.ACCOUNTANT

    fun canAdjustStock(role: Role): Boolean =
        role == Role.OWNER || role == Role.ACCOUNTANT

    fun canDeleteProduct(role: Role): Boolean = role == Role.OWNER

    fun canRemoveOwnAvatar(role: Role): Boolean = role == Role.OWNER

    fun isAvatarMandatory(role: Role): Boolean = role != Role.OWNER

    fun canUpdateInvoicePayment(role: Role, currentUid: String, invoiceCreatedBy: String): Boolean =
        role == Role.OWNER || role == Role.ACCOUNTANT || currentUid == invoiceCreatedBy

    fun canDeleteInvoice(
        role: Role,
        currentUid: String,
        invoiceCreatedBy: String,
        invoiceStatus: String,
    ): Boolean =
        role == Role.OWNER ||
            (currentUid == invoiceCreatedBy && invoiceStatus.equals("Held", ignoreCase = true))

    fun canEditOrRemovePurchaseBill(
        role: Role,
        currentUid: String,
        purchaseCreatedBy: String,
    ): Boolean =
        role == Role.OWNER || role == Role.ACCOUNTANT || currentUid == purchaseCreatedBy

    fun canDeletePurchase(
        role: Role,
        currentUid: String,
        purchaseCreatedBy: String,
        paymentStatus: String,
    ): Boolean =
        role == Role.OWNER ||
            (currentUid == purchaseCreatedBy && paymentStatus.equals("Unpaid", ignoreCase = true))
}
