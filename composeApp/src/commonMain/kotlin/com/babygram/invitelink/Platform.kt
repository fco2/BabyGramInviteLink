package com.babygram.invitelink

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform