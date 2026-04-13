package com.example.paymentapphugin.presentation.payment

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.domain.usecase.ProcessPaymentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PaymentViewModel
    @Inject
    constructor(
        private val processPaymentUseCase: ProcessPaymentUseCase,
        savedStateHandle: SavedStateHandle,
    ) : ViewModel() {
        val initialRequest =
            PaymentAppRequest(
                productId = savedStateHandle.get<Int>("PRODUCT_ID") ?: -1,
                productName = savedStateHandle.get<String>("PRODUCT_NAME") ?: "UNKNOWN",
                price = savedStateHandle.get<Double>("PRICE") ?: 0.0,
                vatRate = savedStateHandle.get<Int>("VAT_RATE") ?: 0,
                registryId = savedStateHandle.get<Int>("REGISTRY_ID") ?: -1,
            )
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
