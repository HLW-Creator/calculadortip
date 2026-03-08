package net_hchg.calculadortip

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform