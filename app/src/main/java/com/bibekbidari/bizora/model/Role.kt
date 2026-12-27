package com.bibekbidari.bizora.model

/**
 * User roles matching Bizora web (`users.role`).
 */
enum class Role(val wireValue: String, val displayLabel: String) {
    OWNER("owner", "Owner"),
    ACCOUNTANT("accountant", "Accountant"),
    STAFF("staff", "Staff");

    companion object {
        fun fromWireValue(value: String?): Role {
            val normalized = value?.trim()?.lowercase()
            return entries.firstOrNull { it.wireValue == normalized } ?: STAFF
        }
    }
}
