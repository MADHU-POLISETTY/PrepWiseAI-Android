package com.example.perp_ai.domain.models

import org.junit.Test
import org.junit.Assert.*

class NotificationTest {
    @Test
    fun testNotificationCreation() {
        val notification = Notification(
            id = "notif1",
            title = "Test Notification",
            message = "This is a test"
        )
        assertEquals("notif1", notification.id)
        assertEquals("Test Notification", notification.title)
        assertEquals("This is a test", notification.message)
    }

    @Test
    fun testNotificationEquality() {
        val notif1 = Notification(id = "1", title = "Test", message = "Message")
        val notif2 = Notification(id = "1", title = "Test", message = "Message")
        assertEquals(notif1, notif2)
    }

    @Test
    fun testNotificationCopy() {
        val notif1 = Notification(id = "1", title = "Test", message = "Message")
        val notif2 = notif1.copy(title = "Updated")
        assertEquals("Updated", notif2.title)
        assertEquals("1", notif2.id)
    }

    @Test
    fun testNotificationWithEmptyTitle() {
        val notif = Notification(id = "1", title = "", message = "Message")
        assertTrue(notif.title.isEmpty())
    }

    @Test
    fun testNotificationWithEmptyMessage() {
        val notif = Notification(id = "1", title = "Title", message = "")
        assertTrue(notif.message.isEmpty())
    }
}
