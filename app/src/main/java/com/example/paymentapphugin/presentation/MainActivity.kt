package com.example.paymentapphugin.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.paymentapphugin.data.repository.PaymentAppRepositoryImpl
import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.domain.usecase.ProcessPaymentUseCase
import com.example.paymentapphugin.presentation.common.AppViewModelFactory
import com.example.paymentapphugin.presentation.payment.PaymentScreen
import com.example.paymentapphugin.presentation.payment.PaymentViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val amount = intent.getDoubleExtra("PRICE", 0.0)
        val productName = intent.getStringExtra("PRODUCT_NAME") ?: "Bilinmiyor"
        val productId = intent.getIntExtra("PRODUCT_ID", -1)
        val vatRate = intent.getIntExtra("VAT_RATE", 0)
        val registryId = intent.getIntExtra("REGISTRY_ID", -1)

        val request =
            PaymentAppRequest(
                productId = productId,
                productName = productName,
                price = amount,
                vatRate = vatRate,
                registryId = registryId,
            )

        // Manual DI
        val repository = PaymentAppRepositoryImpl(applicationContext)
        val processPaymentUseCase = ProcessPaymentUseCase(repository)
        val factory = AppViewModelFactory(processPaymentUseCase, request)
        val viewModel = ViewModelProvider(this, factory)[PaymentViewModel::class.java]

        setContent {
            PaymentScreen(
                request = request,
                viewModel = viewModel,
                onPaymentConcluded = {
                    finish()
                },
            )
        }
    }
}
