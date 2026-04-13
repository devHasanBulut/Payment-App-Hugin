package com.example.paymentapphugin.domain.repository

interface PaymentAppRepository {
    suspend fun sendSocketPaymentRequest(message: String): String

    fun sendResultToRegistry(
        status: Int,
        paymentType: Int,
        registryId: Int,
    )
}
