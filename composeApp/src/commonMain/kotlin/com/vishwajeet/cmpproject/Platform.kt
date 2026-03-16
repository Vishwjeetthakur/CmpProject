package com.vishwajeet.cmpproject

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform