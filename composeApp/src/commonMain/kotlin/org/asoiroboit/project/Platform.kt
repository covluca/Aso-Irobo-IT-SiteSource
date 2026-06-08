package org.asoiroboit.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform