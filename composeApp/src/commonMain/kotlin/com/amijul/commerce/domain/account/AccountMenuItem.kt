package com.amijul.commerce.domain.account

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.ui.graphics.vector.ImageVector

data class AccountMenuItem(
    val id: String,
    val label: String,
    val icon: ImageVector
)


fun menuItems() : List<AccountMenuItem> = listOf(
    AccountMenuItem("orders", "Orders", Icons.AutoMirrored.Outlined.ReceiptLong),
    AccountMenuItem("details", "My Details", Icons.Outlined.ManageAccounts),
    AccountMenuItem("address", "Delivery Address", Icons.Outlined.LocationOn),
    AccountMenuItem("payments", "Payment Methods", Icons.Outlined.CreditCard),
    AccountMenuItem("promo", "Promo Code", Icons.AutoMirrored.Outlined.ReceiptLong),
    AccountMenuItem("notifs", "Notifications", Icons.Outlined.Notifications),
    AccountMenuItem("help", "Help", Icons.AutoMirrored.Outlined.HelpOutline),
    AccountMenuItem("about", "About", Icons.Outlined.Info)
)