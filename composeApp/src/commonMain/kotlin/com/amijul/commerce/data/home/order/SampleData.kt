package com.amijul.commerce.data.home.order

import com.amijul.commerce.domain.home.OrderItem
import com.amijul.commerce.domain.home.OrderStatus
import com.amijul.commerce.domain.home.OrderSummary

fun sampleOrdersActive() = listOf(
    OrderSummary(
        orderNo = "#001",
        storeName = "FreshKart Grocery",
        orderedAt = "2:45 PM",
        eta = "3:30 PM",
        status = OrderStatus.OUT_FOR_DELIVERY,
        driverLine = "Rajesh Kumar is delivering your order",
        items = listOf(
            OrderItem("Amul Taaza Milk", "500ml × 2", 64, "🥛"),
            OrderItem("Aashirvaad Atta", "5kg × 1", 240, "🌾"),
            OrderItem("Toor Dal", "1kg × 1", 120, "🟡")
        )
    ),
    OrderSummary(
        orderNo = "#002",
        storeName = "QuickMart Express",
        orderedAt = "3:15 PM",
        eta = "4:00 PM",
        status = OrderStatus.PREPARING,
        driverLine = null,
        items = listOf(
            OrderItem("Parle-G Biscuits", "200g × 3", 45, "🍪"),
            OrderItem("Real Mango Juice", "1L × 2", 90, "🥭"),
            OrderItem("Maggi Noodles", "70g × 4", 56, "🍜")
        )
    )
)

fun sampleOrdersPast() = listOf(
    OrderSummary(
        orderNo = "#993",
        storeName = "Daily Veggies",
        orderedAt = "Yesterday",
        eta = "Delivered",
        status = OrderStatus.DELIVERED,
        driverLine = null,
        items = listOf(
            OrderItem("Tomato", "1kg", 45, "🍅"),
            OrderItem("Potato", "2kg", 55, "🥔")
        )
    )
)