package com.example.paymentapphugin.domain.model

data class PaymentAppRequest(
    val productId: Int,
    val productName: String,
    val price: Double,
    val vatRate: Int,
    val registryId: Int,
)
