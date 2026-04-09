package com.example.paymentapphugin.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.*
import java.net.Socket

object PaymentSocketManager {
    private const val SERVER_IP = "192.168.1.124" // Gerçek cihaz testi için Mac'in yerel IP'si
    private const val SERVER_PORT = 5000

    suspend fun sendPaymentRequest(message: String): String {
        return withContext(Dispatchers.IO) {
            try {
                val socket = Socket(SERVER_IP, SERVER_PORT)
                val out = PrintWriter(BufferedWriter(OutputStreamWriter(socket.getOutputStream())), true)
                val input = BufferedReader(InputStreamReader(socket.getInputStream()))

                // Mesajı gönder
                out.println(message)

                // Server'dan cevabı bekle (RESULT:SUCCESS gelmeli)
                val response = input.readLine()

                socket.close()
                response ?: "ERROR"
            } catch (e: Exception) {
                e.printStackTrace()
                "CONNECTION_FAILED"
            }
        }
    }
}
