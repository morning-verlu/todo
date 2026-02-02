package org.kukro.todo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform