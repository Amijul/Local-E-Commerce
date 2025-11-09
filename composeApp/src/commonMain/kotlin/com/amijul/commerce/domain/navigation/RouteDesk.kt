package com.amijul.commerce.domain.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

data class RouteDesk(
    val route: Route,
    val label: String,
    val icon: ImageVector?
)

val bottomNavItems = listOf(
    RouteDesk(
        route = Route.Home,
        label = "Home",
        icon = Icons.Outlined.Home
    ),
    RouteDesk(
        route = Route.Order,
        label = "Order",
        icon = Icons.Outlined.ShoppingCart
    ),
    RouteDesk(
        route = Route.Account,
        label = "Account",
        icon = Icons.Outlined.Person
    )
)
