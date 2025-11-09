package com.amijul.commerce.domain.home

fun sampleStores(): List<Store> = listOf(
    Store(
        id = StoreId("s1"),
        name = "Prohelika Style",
        category = StoreCategory.CLOTHING,
        distanceMeters = 250,
        rating = 4.0,
        ratingCount = 120,
        verified = true,
        scheduleFree = true,
        expressFreeForm = 15,
        eta = Eta(15, 20),
        heroImageUrl = null
    ),
    Store(
        id = StoreId("s2"),
        name = "Getwell Pharma",
        category = StoreCategory.PHARMACY,
        distanceMeters = 500,
        rating = 3.7,
        ratingCount = 85,
        verified = true,
        scheduleFree = true,
        expressFreeForm = 30,
        eta = Eta(15, 25),
        heroImageUrl = null
    ),
    Store(
        id = StoreId("s3"),
        name = "FNP Cakes",
        category = StoreCategory.BAKERY,
        distanceMeters = 900,
        rating = 4.5,
        ratingCount = 210,
        verified = true,
        scheduleFree = false,
        expressFreeForm = null,
        eta = Eta(20, 30),
        heroImageUrl = null
    ),
    Store(
        id = StoreId("s4"),
        name = "Daily Fresh Grocer",
        category = StoreCategory.GROCERY,
        distanceMeters = 1200,
        rating = 4.2,
        ratingCount = 340,
        verified = true,
        scheduleFree = true,
        expressFreeForm = 20,
        eta = Eta(25, 35),
        heroImageUrl = null
    )
)