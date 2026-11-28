package com.dxyc.network

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform