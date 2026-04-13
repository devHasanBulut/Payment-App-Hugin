package com.example.paymentapphugin.presentation.payment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.domain.usecase.ProcessPaymentUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class PaymentViewModel(
    private val processPaymentUseCase: ProcessPaymentUseCase,
    private val initialRequest: PaymentAppRequest,
) : ViewModel() {
    private val _paymentConcluded = MutableSharedFlow<Unit>()
    val paymentConcluded = _paymentConcluded.asSharedFlow()

    fun onCashPayment() {
        viewModelScope.launch {
            processPaymentUseCase.processCashPayment(initialRequest)
            _paymentConcluded.emit(Unit)
        }
    }

    fun onCreditPayment() {
        viewModelScope.launch {
            processPaymentUseCase.processCreditPayment(initialRequest)
            _paymentConcluded.emit(Unit)
        }
    }

    fun onQrPayment() {
        viewModelScope.launch {
            processPaymentUseCase.processQrPayment(initialRequest)
            _paymentConcluded.emit(Unit)
        }
    }

    fun onCancelPayment() {
        viewModelScope.launch {
            processPaymentUseCase.cancelPayment(initialRequest.registryId)
            _paymentConcluded.emit(Unit)
        }
    }
}
