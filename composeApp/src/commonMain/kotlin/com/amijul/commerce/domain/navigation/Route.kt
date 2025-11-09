package com.amijul.commerce.domain.navigation

sealed class Route(val title: String) {
    data object Home: Route("Home")
    data object Order: Route("Order")
    data object Account: Route("Account")
}