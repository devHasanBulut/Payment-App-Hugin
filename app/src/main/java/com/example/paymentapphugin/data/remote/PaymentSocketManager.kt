@file:Suppress("ktlint:standard:no-wildcard-imports")

package com.example.paymentapphugin.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.*
import java.net.Socket

object PaymentSocketManager {
    private const val SERVER_IP = "192.168.50.135"
    private const val SERVER_PORT = 5000

    suspend fun sendPaymentRequest(message: String): String =
        withContext(Dispatchers.IO) {
            try {
                val socket = Socket(SERVER_IP, SERVER_PORT)
                val out = PrintWriter(BufferedWriter(OutputStreamWriter(socket.getOutputStream())), true)
                val input = BufferedReader(InputStreamReader(socket.getInputStream()))

                out.println(message)

                val response = input.readLine()

                socket.close()
                response ?: "ERROR"
            } catch (e: Exception) {
                e.printStackTrace()
                "CONNECTION_FAILED"
            }
        }
}
