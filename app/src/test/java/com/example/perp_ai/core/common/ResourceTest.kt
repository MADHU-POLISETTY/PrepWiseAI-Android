package com.example.perp_ai.core.common

import org.junit.Test
import org.junit.Assert.*

class ResourceTest {
    @Test
    fun testSuccessResourceCreation() {
        val data = "test data"
        val resource = Resource.Success(data)
        assertEquals(data, resource.data)
        assertNull(resource.message)
    }

    @Test
    fun testErrorResourceCreation() {
        val message = "Error occurred"
        val resource = Resource.Error<String>(message)
        assertNull(resource.data)
        assertEquals(message, resource.message)
    }

    @Test
    fun testErrorResourceWithData() {
        val data = "partial data"
        val message = "Error occurred"
        val resource = Resource.Error(message, data)
        assertEquals(data, resource.data)
        assertEquals(message, resource.message)
    }

    @Test
    fun testLoadingResourceCreation() {
        val resource = Resource.Loading<String>()
        assertNull(resource.data)
        assertNull(resource.message)
    }

    @Test
    fun testLoadingResourceWithData() {
        val data = "loading data"
        val resource = Resource.Loading(data)
        assertEquals(data, resource.data)
    }

    @Test
    fun testSuccessResourceIsSuccess() {
        val resource = Resource.Success("data")
        assertTrue(resource is Resource.Success)
    }

    @Test
    fun testErrorResourceIsError() {
        val resource = Resource.Error<String>("error")
        assertTrue(resource is Resource.Error)
    }

    @Test
    fun testLoadingResourceIsLoading() {
        val resource = Resource.Loading<String>()
        assertTrue(resource is Resource.Loading)
    }

    @Test
    fun testMultipleSuccessResources() {
        val resource1 = Resource.Success(1)
        val resource2 = Resource.Success(2)
        assertEquals(1, resource1.data)
        assertEquals(2, resource2.data)
    }

    @Test
    fun testResourceWithNullData() {
        val resource = Resource.Success(null)
        assertNull(resource.data)
    }
}
