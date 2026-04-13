package com.example.paymentapphugin.presentation.payment

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.paymentapphugin.domain.model.PaymentAppRequest
import com.example.paymentapphugin.presentation.payment.components.SummaryRow

@Suppress("ktlint:standard:function-naming")
@SuppressLint("DefaultLocale")
@Composable
fun PaymentScreen(
    request: PaymentAppRequest,
    viewModel: PaymentViewModel,
    onPaymentConcluded: () -> Unit,
) {
    LaunchedEffect(key1 = true) {
        viewModel.paymentConcluded.collect {
            onPaymentConcluded()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Payment Details",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp),
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    SummaryRow(label = "Product ID:", value = request.productId.toString())
                    SummaryRow(label = "Product Name:", value = request.productName)
                    SummaryRow(label = "Price:", value = String.format("%.2f TL", request.price))
                    SummaryRow(label = "VAT Rate:", value = "%${request.vatRate}")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    viewModel.onCashPayment()
                },
                modifier = Modifier.fillMaxWidth(0.8f).padding(8.dp),
            ) {
                Text("Cash Payment")
            }

            Button(
                onClick = {
                    viewModel.onCreditPayment()
                },
                modifier = Modifier.fillMaxWidth(0.8f).padding(8.dp),
            ) {
                Text("Credit Payment")
            }

            Button(
                onClick = {
                    viewModel.onQrPayment()
                },
                modifier = Modifier.fillMaxWidth(0.8f).padding(8.dp),
            ) {
                Text("QR Payment")
            }

            OutlinedButton(
                onClick = {
                    viewModel.onCancelPayment()
                },
                modifier = Modifier.fillMaxWidth(0.8f).padding(8.dp),
            ) {
                Text("Cancel Payment")
            }
        }
    }
}
