package com.amijul.commerce.domain.account

data class AccountUser(
    val name: String?,
    val email: String?,
    val avatarUrl: String? = null,
    val isLogin: Boolean = false
)

fun userData(): AccountUser =
    AccountUser(name = "Amijul Mondal", email = "amijul@gmail.com", isLogin = true)