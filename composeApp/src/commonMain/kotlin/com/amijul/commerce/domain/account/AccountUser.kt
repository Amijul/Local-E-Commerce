package com.amijul.commerce.domain.account

data class AccountUser(
    val name: String?,
    val email: String?,
    val avatarUrl: String? = null,
    val isLogin: Boolean = false
)

fun userData(): AccountUser =
    AccountUser(name = "Aditi Halder", email = "Ahalder97@gmail.com", isLogin = true)