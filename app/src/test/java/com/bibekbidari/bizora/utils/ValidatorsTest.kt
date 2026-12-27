package com.bibekbidari.bizora.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ValidatorsTest {
    @Test
    fun validateEmail_validAndInvalid() {
        assertNull(Validators.validateEmail("owner@bizora.com"))
        assertNotNull(Validators.validateEmail("invalid-email"))
        assertNotNull(Validators.validateEmail(""))
    }

    @Test
    fun validatePhone_validAndInvalid() {
        assertNull(Validators.validatePhone("+977-9801234567"))
        assertNull(Validators.validatePhone("9841000000"))
        assertNotNull(Validators.validatePhone("123"))
        assertNotNull(Validators.validatePhone("abc-9841"))
    }

    @Test
    fun validatePasswordStrength_rulesMatchWeb() {
        assertNull(Validators.validatePasswordStrength("Bizora123"))
        assertNotNull(Validators.validatePasswordStrength("short1"))
        assertNotNull(Validators.validatePasswordStrength("onlyletters"))
        assertNotNull(Validators.validatePasswordStrength("12345678"))
    }

    @Test
    fun validatePanOrVatNumber_requiresNineDigitsWhenPresent() {
        assertNull(Validators.validatePanOrVatNumber(""))
        assertNull(Validators.validatePanOrVatNumber("123456789"))
        assertNotNull(Validators.validatePanOrVatNumber("12345"))
    }

    @Test
    fun validateOwnerRegistration_validAndMissingTerms() {
        assertNull(
            Validators.validateOwnerRegistration(
                fullName = "Bibek Bidari",
                businessName = "Bizora Mart",
                businessType = "Retail Shop",
                email = "bibek@bizora.com",
                phone = "9841000000",
                password = "Password1",
                confirmPassword = "Password1",
                vatNumber = "601234567",
                acceptedTerms = true,
            )
        )
        assertEquals(
            "You must agree to the Terms and Conditions",
            Validators.validateOwnerRegistration(
                fullName = "Bibek Bidari",
                businessName = "Bizora Mart",
                businessType = "Retail Shop",
                email = "bibek@bizora.com",
                phone = "9841000000",
                password = "Password1",
                confirmPassword = "Password1",
                vatNumber = "",
                acceptedTerms = false,
            )
        )
    }

    @Test
    fun validateProduct_validAndInvalidSku() {
        assertNull(
            Validators.validateProduct(
                sku = "SKU-001_A",
                name = "Basmati Rice 5kg",
                category = "Groceries",
                unit = "pack",
                costPrice = 950.0,
                sellingPrice = 1100.0,
                stockQty = 20,
                reorderLevel = 5,
            )
        )
        assertNotNull(
            Validators.validateProduct(
                sku = "A",
                name = "Rice",
                category = "Groceries",
                unit = "pack",
                costPrice = 950.0,
                sellingPrice = 1100.0,
                stockQty = 20,
                reorderLevel = 5,
            )
        )
    }

    @Test
    fun validatePurchase_paidCannotExceedTotal() {
        assertNull(
            Validators.validatePurchase(
                billNumber = "SUP-101",
                supplierName = "Himalayan Distributors",
                itemCount = 4,
                totalAmount = 5000.0,
                paidAmount = 2500.0,
                paymentStatus = "Partial",
                purchaseDate = "2026-12-27",
            )
        )
        assertEquals(
            "Paid amount must be between 0 and total amount",
            Validators.validatePurchase(
                billNumber = "SUP-101",
                supplierName = "Himalayan Distributors",
                itemCount = 4,
                totalAmount = 5000.0,
                paidAmount = 6000.0,
                paymentStatus = "Paid",
                purchaseDate = "2026-12-27",
            )
        )
    }
}
