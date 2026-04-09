package com.example.paymentapphugin

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // RegistryApp'ten gelen verileri yakala
        val amount = intent.getDoubleExtra("AMOUNT", 0.0)
        val registryId = intent.getIntExtra("REGISTRY_ID", -1)

        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "ÖDEME EKRANI", fontSize = 24.sp, modifier = Modifier.padding(16.dp))
                    Text(text = "Tutar: $amount TL", fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = { sendResultToRegistry(3, 12, registryId) }, // 3: Success, 12: Credit
                        modifier = Modifier.fillMaxWidth(0.8f).padding(8.dp)
                    ) {
                        Text("Pay With Credit Card")
                    }

                    Button(
                        onClick = { sendResultToRegistry(3, 11, registryId) }, // 3: Success, 11: Cash
                        modifier = Modifier.fillMaxWidth(0.8f).padding(8.dp)
                    ) {
                        Text("Pay Wiht Cash")
                    }

                    OutlinedButton(
                        onClick = { sendResultToRegistry(2, 0, registryId) }, // 2: Cancelled
                        modifier = Modifier.fillMaxWidth(0.8f).padding(8.dp)
                    ) {
                        Text("Cancel")
                    }
                }
            }
        }
    }

    private fun sendResultToRegistry(status: Int, paymentType: Int, id: Int) {
        // Intent oluştururken AKSİYON adını eklediğinden emin ol
        val intent = Intent("PAYMENT_RESULT_ACTION").apply {
            component = ComponentName(
                "com.example.registryapphugin",
                "com.example.registryapphugin.service.RegistryAppService"
            )
            putExtra("STATUS", status)
            putExtra("PAYMENT_TYPE", paymentType)
            putExtra("REGISTRY_ID", id)
        }



        println("PaymentApp: Sonuç RegistryApp'e gönderiliyor...")
        startService(intent)
        finish()
    }
}