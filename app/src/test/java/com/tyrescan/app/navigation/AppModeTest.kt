package com.tyrescan.app.navigation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AppModeTest {

    @Test
    fun thereAreExactlyTwoModes() {
        assertEquals(2, AppMode.entries.size)
    }

    @Test
    fun modeRoutesAreUnique() {
        val routes = AppMode.entries.map { it.route }
        assertEquals(routes.size, routes.toSet().size)
    }

    @Test
    fun modeRoutesDoNotClashWithOtherScreens() {
        AppMode.entries.forEach { mode ->
            assertNotEquals(Routes.WELCOME, mode.route)
            assertNotEquals(Routes.MODE_SELECTION, mode.route)
        }
    }

    @Test
    fun fromRouteFindsTheMatchingMode() {
        assertEquals(AppMode.Consumer, AppMode.fromRoute("consumer_dashboard"))
        assertEquals(AppMode.Professional, AppMode.fromRoute("professional_dashboard"))
    }

    @Test
    fun fromRouteReturnsNullForUnknownOrMissingRoutes() {
        assertNull(AppMode.fromRoute("welcome"))
        assertNull(AppMode.fromRoute(null))
    }
}
