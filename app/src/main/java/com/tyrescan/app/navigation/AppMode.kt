package com.tyrescan.app.navigation

/** The two modes of the single TyreScan application. */
enum class AppMode(val route: String, val displayName: String) {
    Consumer(route = "consumer_dashboard", displayName = "Consumer Mode"),
    Professional(route = "professional_dashboard", displayName = "Professional Mode");

    companion object {
        /** Returns the mode that owns [route], or null if no mode uses it. */
        fun fromRoute(route: String?): AppMode? = entries.firstOrNull { it.route == route }
    }
}

/** Navigation routes that do not belong to a mode. */
object Routes {
    const val WELCOME = "welcome"
    const val MODE_SELECTION = "mode_selection"
}
