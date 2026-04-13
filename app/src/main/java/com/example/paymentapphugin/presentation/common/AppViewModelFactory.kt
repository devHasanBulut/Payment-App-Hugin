package com.example.paymentapphugin.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.domain.usecase.ProcessPaymentUseCase
import com.example.paymentapphugin.presentation.payment.PaymentViewModel

class AppViewModelFactory(
    private val processPaymentUseCase: ProcessPaymentUseCase,
    private val initialRequest: PaymentAppRequest,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PaymentViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PaymentViewModel(processPaymentUseCase, initialRequest) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
