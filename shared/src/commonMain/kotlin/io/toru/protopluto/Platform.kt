package io.toru.protopluto

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform