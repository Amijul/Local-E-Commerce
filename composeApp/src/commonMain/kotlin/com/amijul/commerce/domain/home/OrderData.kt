package com.amijul.commerce.domain.home



enum class OrderStatus { PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED }


data class OrderItem(
    val name: String,
    val note: String,
    val priceInr: Int,
    val emoji: String = "🛒"
)

data class OrderSummary(
    val orderNo: String,        // e.g., "#001"
    val storeName: String,
    val orderedAt: String,      // "2:45 PM"
    val eta: String,            // "3:30 PM" or "15–20 min"
    val status: OrderStatus,
    val driverLine: String?,    // "Rajesh Kumar is delivering your order"
    val items: List<OrderItem>
) {
    val totalInr: Int get() = items.sumOf { it.priceInr }
}