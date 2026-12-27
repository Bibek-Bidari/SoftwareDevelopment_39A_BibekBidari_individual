package com.bibekbidari.bizora.utils

/**
 * Validation rules ported from Bizora web `backend/src/utils/validator.js`
 * so Android enforces identical business constraints.
 */
object Validators {
    private val EMAIL_REGEX = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
    private val PHONE_REGEX = Regex("^[+]?[\\d\\s()-]{7,20}$")
    private val SKU_REGEX = Regex("^[A-Za-z0-9_-]{2,60}$")
    private val PASSWORD_STRENGTH_REGEX = Regex("^(?=.*[A-Za-z])(?=.*\\d).{8,72}$")
    private val ISO_DATE_REGEX = Regex("^\\d{4}-\\d{2}-\\d{2}$")

    val BUSINESS_TYPES = listOf(
        "Retail Shop",
        "Wholesale",
        "Pharmacy",
        "Service Business",
        "Other",
    )

    val PRODUCT_CATEGORIES = listOf(
        "Groceries",
        "Beverages",
        "Medicine",
        "Electronics",
        "Personal Care",
        "Stationery",
        "Services",
        "Other",
    )

    val PRODUCT_UNITS = listOf("pcs", "kg", "box", "pack", "bottle", "liter")
    val TEAM_ASSIGNABLE_ROLES = listOf("accountant", "staff")
    val INVOICE_PAYMENT_MODES = listOf("Cash", "Fonepay", "Card", "Khata / Due")
    val PAYMENT_STATUSES = listOf("Paid", "Partial", "Unpaid")

    fun validateEmail(email: String): String? {
        val trimmed = email.trim()
        return if (!EMAIL_REGEX.matches(trimmed)) "Email is not valid" else null
    }

    fun validatePhone(phone: String): String? {
        val trimmed = phone.trim()
        val digits = trimmed.filter { it.isDigit() }
        return if (!PHONE_REGEX.matches(trimmed) || digits.length !in 7..15) {
            "Enter a valid phone number"
        } else {
            null
        }
    }

    fun validatePasswordStrength(password: String): String? {
        if (password.length < 8) return "Password must be at least 8 characters"
        if (password.length > 72) return "Password must be at most 72 characters"
        if (!PASSWORD_STRENGTH_REGEX.matches(password)) {
            return "Password must include at least one letter and one number"
        }
        return null
    }

    fun validatePanOrVatNumber(vatNumber: String): String? {
        val trimmed = vatNumber.trim()
        if (trimmed.isEmpty()) return null
        val digits = trimmed.filter { it.isDigit() }
        return if (digits.length != 9) "PAN / VAT number must be 9 digits" else null
    }

    fun validateLogin(email: String, password: String): String? {
        if (email.trim().isEmpty() || password.isEmpty()) {
            return "Email and password are required"
        }
        return validateEmail(email)
    }

    fun validateOwnerRegistration(
        fullName: String,
        businessName: String,
        businessType: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String,
        vatNumber: String,
        acceptedTerms: Boolean,
    ): String? {
        val cleanName = fullName.trim()
        if (cleanName.length !in 2..100) {
            return "Full name must be between 2 and 100 characters"
        }
        val cleanBiz = businessName.trim()
        if (cleanBiz.length !in 2..120) {
            return "Business or store name must be between 2 and 120 characters"
        }
        if (businessType.trim() !in BUSINESS_TYPES) {
            return "Please select a valid business type"
        }
        validateEmail(email)?.let { return it }
        validatePhone(phone)?.let { return it }
        validatePasswordStrength(password)?.let { return it }
        if (confirmPassword != password) {
            return "Passwords do not match"
        }
        validatePanOrVatNumber(vatNumber)?.let { return it }
        if (!acceptedTerms) {
            return "You must agree to the Terms and Conditions"
        }
        return null
    }

    fun validateProduct(
        sku: String,
        name: String,
        category: String,
        unit: String,
        costPrice: Double?,
        sellingPrice: Double?,
        stockQty: Int?,
        reorderLevel: Int?,
    ): String? {
        if (!SKU_REGEX.matches(sku.trim())) {
            return "SKU must be 2–60 characters (letters, numbers, hyphens, underscores)"
        }
        if (name.trim().length !in 2..120) {
            return "Product name must be between 2 and 120 characters"
        }
        if (category.trim() !in PRODUCT_CATEGORIES) {
            return "Please select a valid product category"
        }
        if (unit.trim() !in PRODUCT_UNITS) {
            return "Please select a valid product unit"
        }
        if (costPrice == null || !costPrice.isFinite() || costPrice < 0.0) {
            return "Cost price must be 0 or greater"
        }
        if (sellingPrice == null || !sellingPrice.isFinite() || sellingPrice < 0.0) {
            return "Selling price must be 0 or greater"
        }
        if (stockQty == null || stockQty < 0) {
            return "Stock quantity must be a whole number (0 or greater)"
        }
        if (reorderLevel == null || reorderLevel < 0) {
            return "Reorder level must be a whole number (0 or greater)"
        }
        return null
    }

    fun validateStockAdjustment(stockQty: Int?, reorderLevel: Int? = 0): String? {
        if (stockQty == null || stockQty < 0) {
            return "Stock quantity must be a whole number (0 or greater)"
        }
        if (reorderLevel != null && reorderLevel < 0) {
            return "Reorder level must be a whole number (0 or greater)"
        }
        return null
    }

    fun validatePurchase(
        billNumber: String,
        supplierName: String,
        itemCount: Int?,
        totalAmount: Double?,
        paidAmount: Double?,
        paymentStatus: String?,
        purchaseDate: String?,
    ): String? {
        if (billNumber.trim().length !in 2..60) {
            return "Bill number must be between 2 and 60 characters"
        }
        if (supplierName.trim().length !in 2..120) {
            return "Supplier name must be between 2 and 120 characters"
        }
        if (itemCount == null || itemCount < 1) {
            return "Item count must be a whole number of at least 1"
        }
        if (totalAmount == null || !totalAmount.isFinite() || totalAmount <= 0.0) {
            return "Total amount must be greater than 0"
        }
        if (paidAmount == null || !paidAmount.isFinite() || paidAmount < 0.0 || paidAmount > totalAmount) {
            return "Paid amount must be between 0 and total amount"
        }
        if (!paymentStatus.isNullOrBlank() && paymentStatus.trim() !in PAYMENT_STATUSES) {
            return "Payment status must be Paid, Partial, or Unpaid"
        }
        if (!purchaseDate.isNullOrBlank() && !ISO_DATE_REGEX.matches(purchaseDate.trim())) {
            return "Purchase date must be in YYYY-MM-DD format"
        }
        return null
    }

    fun validateInvoiceMeta(
        customerName: String,
        paymentMode: String,
        itemCount: Int,
        discount: Double,
        amountPaid: Double,
    ): String? {
        if (customerName.trim().length < 2) {
            return "Customer name is required"
        }
        if (paymentMode.trim() !in INVOICE_PAYMENT_MODES) {
            return "Select a valid payment mode"
        }
        if (itemCount < 1) {
            return "Add at least one product item to create an invoice"
        }
        if (!discount.isFinite() || discount < 0.0) {
            return "Discount must be 0 or greater"
        }
        if (!amountPaid.isFinite() || amountPaid < 0.0) {
            return "Amount paid must be 0 or greater"
        }
        return null
    }

    fun validateTeamMember(
        name: String,
        email: String,
        phone: String,
        password: String,
        role: String,
    ): String? {
        if (name.trim().length !in 2..100) {
            return "Full name must be between 2 and 100 characters"
        }
        validateEmail(email)?.let { return it }
        validatePhone(phone)?.let { return it }
        validatePasswordStrength(password)?.let { return it }
        if (role.trim() !in TEAM_ASSIGNABLE_ROLES) {
            return "Role must be accountant or staff"
        }
        return null
    }

    fun validateProfileUpdate(name: String, phone: String, designation: String): String? {
        if (name.trim().length !in 2..100) {
            return "Full name must be between 2 and 100 characters"
        }
        validatePhone(phone)?.let { return it }
        if (designation.trim().length > 80) {
            return "Designation must be at most 80 characters"
        }
        return null
    }
}
