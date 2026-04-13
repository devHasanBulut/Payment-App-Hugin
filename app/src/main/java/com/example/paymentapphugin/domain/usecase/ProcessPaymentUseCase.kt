package com.example.paymentapphugin.domain.usecase

import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.domain.repository.PaymentAppRepository

class ProcessPaymentUseCase(
    private val repository: PaymentAppRepository,
) {
    fun processCashPayment(request: PaymentAppRequest) {
        repository.sendResultToRegistry(status = 1, paymentType = 11, registryId = request.registryId)
    }

    suspend fun processCreditPayment(request: PaymentAppRequest) {
        val requestData = "type=credit,price=${request.price}"
        val response = repository.sendSocketPaymentRequest(requestData)
        if (response.contains("00")) {
            repository.sendResultToRegistry(status = 2, paymentType = 12, registryId = request.registryId)
        } else {
            repository.sendResultToRegistry(status = 99, paymentType = 0, registryId = request.registryId)
        }
    }

    suspend fun processQrPayment(request: PaymentAppRequest) {
        val qrContent =
            "product id=${request.productId}, " +
                "product name=${request.productName}, " +
                "price=${request.price}, vat rate=${request.vatRate}"
        val response = repository.sendSocketPaymentRequest("type=qrcode,$qrContent")

        if (response.contains("00")) {
            repository.sendResultToRegistry(status = 3, paymentType = 13, registryId = request.registryId)
        } else {
            repository.sendResultToRegistry(status = 99, paymentType = 0, registryId = request.registryId)
        }
    }

    fun cancelPayment(registryId: Int) {
        repository.sendResultToRegistry(status = 99, paymentType = 0, registryId = registryId)
    }
}
