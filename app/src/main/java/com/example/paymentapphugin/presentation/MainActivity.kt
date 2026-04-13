package com.example.paymentapphugin.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.ViewModelProvider
import com.example.paymentapphugin.data.repository.PaymentAppRepositoryImpl
import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.domain.usecase.ProcessPaymentUseCase
import com.example.paymentapphugin.presentation.payment.PaymentScreen
import com.example.paymentapphugin.presentation.payment.PaymentViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: PaymentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PaymentScreen(
                request = viewModel.initialRequest,
                viewModel = viewModel,
                onPaymentConcluded = {
                    finish()
                },
            )
        }
    }
}
