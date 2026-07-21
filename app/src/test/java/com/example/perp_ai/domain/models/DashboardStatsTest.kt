package com.example.perp_ai.domain.models

import org.junit.Test
import org.junit.Assert.*

class DashboardStatsTest {
    @Test
    fun testDashboardStatsCreation() {
        val stats = DashboardStats(
            totalInterviews = 10,
            averageScore = 85.5,
            completedInterviews = 8,
            recentPerformance = listOf(80, 85, 90)
        )
        assertEquals(10, stats.totalInterviews)
        assertEquals(85.5, stats.averageScore, 0.01)
        assertEquals(8, stats.completedInterviews)
        assertEquals(3, stats.recentPerformance.size)
    }

    @Test
    fun testDashboardStatsDefault() {
        val stats = DashboardStats()
        assertEquals(0, stats.totalInterviews)
        assertEquals(0.0, stats.averageScore, 0.01)
        assertEquals(0, stats.completedInterviews)
        assertTrue(stats.recentPerformance.isEmpty())
    }

    @Test
    fun testDashboardStatsCopy() {
        val stats1 = DashboardStats(
            totalInterviews = 10,
            averageScore = 85.5,
            completedInterviews = 8,
            recentPerformance = listOf(80, 85, 90)
        )
        val stats2 = stats1.copy(totalInterviews = 12)
        assertEquals(12, stats2.totalInterviews)
        assertEquals(85.5, stats2.averageScore, 0.01)
    }

    @Test
    fun testDashboardStatsWithHighScore() {
        val stats = DashboardStats(averageScore = 95.0)
        assertEquals(95.0, stats.averageScore, 0.01)
    }

    @Test
    fun testDashboardStatsWithLowScore() {
        val stats = DashboardStats(averageScore = 50.0)
        assertEquals(50.0, stats.averageScore, 0.01)
    }

    @Test
    fun testDashboardStatsPerformanceList() {
        val performance = listOf(70, 75, 80, 85, 90)
        val stats = DashboardStats(recentPerformance = performance)
        assertEquals(5, stats.recentPerformance.size)
    }

    @Test
    fun testDashboardStatsEquality() {
        val stats1 = DashboardStats(
            totalInterviews = 10,
            averageScore = 85.5,
            completedInterviews = 8,
            recentPerformance = listOf(80, 85, 90)
        )
        val stats2 = DashboardStats(
            totalInterviews = 10,
            averageScore = 85.5,
            completedInterviews = 8,
            recentPerformance = listOf(80, 85, 90)
        )
        assertEquals(stats1, stats2)
    }

    @Test
    fun testDashboardStatsHashCode() {
        val stats1 = DashboardStats(
            totalInterviews = 10,
            averageScore = 85.5
        )
        val stats2 = DashboardStats(
            totalInterviews = 10,
            averageScore = 85.5
        )
        assertEquals(stats1.hashCode(), stats2.hashCode())
    }
}
