package com.example.perp_ai.domain.models

import org.junit.Test
import org.junit.Assert.*
import java.util.UUID

class InterviewModelsTest {
    @Test
    fun testQuestionCreation() {
        val question = Question(
            id = UUID.randomUUID().toString(),
            text = "What is Kotlin?",
            options = listOf("A", "B", "C"),
            keywords = listOf("Kotlin"),
            correctAnswer = "A",
            category = "Programming"
        )
        assertNotNull(question.id)
        assertEquals("What is Kotlin?", question.text)
        assertEquals(3, question.options.size)
    }

    @Test
    fun testQuestionWithEmptyOptions() {
        val question = Question(
            id = UUID.randomUUID().toString(),
            text = "Test?",
            options = emptyList(),
            keywords = listOf("test"),
            correctAnswer = "Answer",
            category = "Test"
        )
        assertTrue(question.options.isEmpty())
    }

    @Test
    fun testInterviewResultCreation() {
        val result = InterviewResult(
            id = "result1",
            userId = "user1",
            score = 85.5,
            feedback = "Good performance",
            timestamp = System.currentTimeMillis()
        )
        assertEquals("result1", result.id)
        assertEquals("user1", result.userId)
        assertEquals(85.5, result.score, 0.01)
    }

    @Test
    fun testInterviewTypeEnum() {
        val types = listOf(
            InterviewType.TECHNICAL,
            InterviewType.HR,
            InterviewType.APTITUDE
        )
        assertEquals(3, types.size)
    }

    @Test
    fun testFeedbackDataCreation() {
        val feedback = FeedbackData(
            score = 90,
            summary = "Excellent",
            strengths = listOf("Fast", "Accurate"),
            improvements = listOf("Communication")
        )
        assertEquals(90, feedback.score)
        assertEquals("Excellent", feedback.summary)
    }

    @Test
    fun testInterviewHistoryCreation() {
        val history = InterviewHistory(
            id = "hist1",
            userId = "user1",
            type = InterviewType.TECHNICAL,
            score = 80,
            date = System.currentTimeMillis()
        )
        assertEquals("hist1", history.id)
        assertEquals(InterviewType.TECHNICAL, history.type)
    }
}
