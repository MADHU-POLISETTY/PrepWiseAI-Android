package com.example.perp_ai.domain.models

import org.junit.Test
import org.junit.Assert.*

class UserTest {
    @Test
    fun testUserCreation() {
        val user = User(uid = "123", email = "test@test.com", name = "Test User")
        assertEquals("123", user.uid)
        assertEquals("test@test.com", user.email)
        assertEquals("Test User", user.name)
    }

    @Test
    fun testUserEquality() {
        val user1 = User(uid = "123", email = "test@test.com", name = "Test")
        val user2 = User(uid = "123", email = "test@test.com", name = "Test")
        assertEquals(user1, user2)
    }

    @Test
    fun testUserCopy() {
        val user1 = User(uid = "123", email = "test@test.com", name = "Test")
        val user2 = user1.copy(name = "Updated")
        assertEquals("Updated", user2.name)
        assertEquals("123", user2.uid)
    }

    @Test
    fun testUserWithEmptyEmail() {
        val user = User(uid = "123", email = "", name = "Test")
        assertTrue(user.email.isEmpty())
    }

    @Test
    fun testUserWithEmptyName() {
        val user = User(uid = "123", email = "test@test.com", name = "")
        assertTrue(user.name.isEmpty())
    }

    @Test
    fun testUserUidIsNotNull() {
        val user = User(uid = "123", email = "test@test.com", name = "Test")
        assertNotNull(user.uid)
    }

    @Test
    fun testUserEmailIsNotNull() {
        val user = User(uid = "123", email = "test@test.com", name = "Test")
        assertNotNull(user.email)
    }

    @Test
    fun testUserNameIsNotNull() {
        val user = User(uid = "123", email = "test@test.com", name = "Test")
        assertNotNull(user.name)
    }

    @Test
    fun testUserHashCode() {
        val user1 = User(uid = "123", email = "test@test.com", name = "Test")
        val user2 = User(uid = "123", email = "test@test.com", name = "Test")
        assertEquals(user1.hashCode(), user2.hashCode())
    }
}
