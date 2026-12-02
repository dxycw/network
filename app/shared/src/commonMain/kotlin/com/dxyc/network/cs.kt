package com.dxyc.network

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.statement.*
import kotlinx.coroutines.launch


@Composable
fun a() {
    var status by remember { mutableStateOf("") }
    var body_length by remember { mutableStateOf("") }
    val client = HttpClient(CIO)
    val scope =  rememberCoroutineScope()
    scope.launch {
        try {
            val response: HttpResponse = client.get("https://httpbin.org/get")
            val text: String = response.bodyAsText()

            status = "status = ${response.status.value}" // status = 200（如果一切正常）
            body_length = "body length = ${text.length}"      // body length=...
        } finally {
            client.close()
        }
    }
    Column {
        Text(status)
        Text(body_length)
    }
}