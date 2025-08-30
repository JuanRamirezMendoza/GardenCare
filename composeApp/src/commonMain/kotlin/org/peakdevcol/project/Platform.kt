package org.peakdevcol.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform