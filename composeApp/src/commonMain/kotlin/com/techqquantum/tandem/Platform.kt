package com.techqquantum.tandem

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform