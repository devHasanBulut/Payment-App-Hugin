package com.example.paymentapphugin.data.repository

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import com.example.paymentapphugin.data.remote.PaymentSocketManager
import com.example.paymentapphugin.domain.repository.PaymentAppRepository

class PaymentAppRepositoryImpl(
    private val context: Context,
) : PaymentAppRepository {
    override suspend fun sendSocketPaymentRequest(message: String): String = PaymentSocketManager.sendPaymentRequest(message)

    override fun sendResultToRegistry(
        status: Int,
        paymentType: Int,
        registryId: Int,
    ) {
        val intent =
            Intent("PAYMENT_RESULT_ACTION").apply {
                component =
                    ComponentName(
                        "com.example.registryapphugin",
                        "com.example.registryapphugin.data.RegistryAppService",
                    )
                putExtra("STATUS", status)
                putExtra("PAYMENT_TYPE", paymentType)
                putExtra("REGISTRY_ID", registryId)
            }

        println("PaymentApp: Sonuç RegistryApp'e gönderiliyor...")
        context.startService(intent)
    }
}
