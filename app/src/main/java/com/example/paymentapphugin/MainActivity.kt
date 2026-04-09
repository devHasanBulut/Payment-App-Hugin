package com.example.paymentapphugin

import android.annotation.SuppressLint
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
    @SuppressLint("DefaultLocale")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        intent.extras?.keySet()?.forEach { key ->
            println("PaymentApp Intent LOG: Key=$key, Value=${intent.extras?.get(key)}")
        }

        val amount = intent.getDoubleExtra("PRICE", 0.0)

        // 2. String
        val productName = intent.getStringExtra("PRODUCT_NAME") ?: "Bilinmiyor"

        // 3. Int
        val productId = intent.getIntExtra("PRODUCT_ID", -1)

        // 4. Int (RegistryDomainModel'de Int olduğu için getIntExtra!)
        val vatRate = intent.getIntExtra("VAT_RATE", 0)

        // 5. Int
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

                    Text(
                        text = "Payment Details",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            SummaryRow(label = "Product ID:", value = productId.toString())
                            SummaryRow(label = "Product Name:", value = productName)
                            SummaryRow(label = "Price:", value = String.format("%.2f TL", amount))
                            SummaryRow(label = "VAT Rate:", value = "%$vatRate")
                        }
                    }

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