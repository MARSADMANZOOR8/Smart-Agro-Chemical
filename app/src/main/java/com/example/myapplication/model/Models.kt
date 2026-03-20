package com.example.myapplication.model

enum class UserRole {
    CEO, SALES_OFFICER
}

enum class TransactionStatus {
    PENDING, APPROVED, COUNTERED, DECLINED
}

data class User(
    val uid: String = "",
    val name: String = "",
    val role: UserRole = UserRole.SALES_OFFICER,
    val area: String = "",
    val target: Double = 100000.0,
    val currentSales: Double = 0.0
)

data class Product(
    val pid: String = "",
    val name: String = "",
    val stockCount: Int = 0,
    val isComingSoon: Boolean = false,
    val status: String = "In Stock" // e.g., "In Stock", "Sold Out"
)

data class SaleTransaction(
    val id: String = "",
    val soId: String = "",
    val soName: String = "",
    val productId: String = "",
    val productName: String = "",
    val quantity: Int = 0,
    val amount: Double = 1000.0,
    val deliveryDate: String = "",
    val status: TransactionStatus = TransactionStatus.PENDING,
    val counterPrice: Double? = null,
    val counterDate: String? = null
)
