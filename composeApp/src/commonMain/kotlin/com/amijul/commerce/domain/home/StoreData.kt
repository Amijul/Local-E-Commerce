package com.amijul.commerce.domain.home

import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

@Serializable
enum class StoreCategory {
    CLOTHING, PHARMACY, BAKERY, GROCERY, ELECTRONICS, OTHER
}

@JvmInline
@Serializable
value class StoreId(val value: String)

@Serializable
data class StoreTag(
    val label: String
)

@Serializable
data class Eta(
    val minMinutes: Int,
    val maxMinutes: Int
)

data class Store(
    val id: StoreId,
    val name: String,
    val category: StoreCategory,
    val distanceMeters: Int? = null,
    val rating: Double? = null,
    val ratingCount: Int = 0,
    val verified: Boolean = false,
    val scheduleFree: Boolean = false,
    val expressFreeForm: Int? = null,
    val eta: Eta? = null,
    val heroImageUrl: String? = null,
    val tags: List<StoreTag> = emptyList()
)

@Serializable
data class Product(
    val id: String,
    val storeId: StoreId,
    val name: String,
    val price: Double,
    val imageUrl: String? = null,
    val inStock: Boolean = true
)
