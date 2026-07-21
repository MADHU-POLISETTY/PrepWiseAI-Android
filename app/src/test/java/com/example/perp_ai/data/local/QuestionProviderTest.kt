package com.example.perp_ai.data.local

import org.junit.Test
import org.junit.Assert.*

class QuestionProviderTest {
    @Test
    fun testGetJavaQuestions() {
        val questions = QuestionProvider.getQuestionsForCategory("java")
        assertNotNull(questions)
        assertTrue(questions.isNotEmpty())
    }

    @Test
    fun testGetJavaQuestionsCount() {
        val questions = QuestionProvider.getQuestionsForCategory("java")
        assertTrue(questions.size >= 2)
    }

    @Test
    fun testGetPythonQuestions() {
        val questions = QuestionProvider.getQuestionsForCategory("python")
        assertNotNull(questions)
    }

    @Test
    fun testGetDBMSQuestions() {
        val questions = QuestionProvider.getQuestionsForCategory("dbms")
        assertNotNull(questions)
    }

    @Test
    fun testGetUnknownCategory() {
        val questions = QuestionProvider.getQuestionsForCategory("unknown")
        assertTrue(questions.isEmpty())
    }

    @Test
    fun testCategoryInsensitive() {
        val questionsLower = QuestionProvider.getQuestionsForCategory("java")
        val questionsUpper = QuestionProvider.getQuestionsForCategory("JAVA")
        assertEquals(questionsLower.size, questionsUpper.size)
    }

    @Test
    fun testJavaQuestionHasText() {
        val questions = QuestionProvider.getQuestionsForCategory("java")
        assertTrue(questions.all { it.text.isNotEmpty() })
    }

    @Test
    fun testJavaQuestionHasKeywords() {
        val questions = QuestionProvider.getQuestionsForCategory("java")
        assertTrue(questions.all { it.keywords.isNotEmpty() })
    }

    @Test
    fun testJavaQuestionHasCorrectAnswer() {
        val questions = QuestionProvider.getQuestionsForCategory("java")
        assertTrue(questions.all { it.correctAnswer.isNotEmpty() })
    }

    @Test
    fun testJavaQuestionHasCategory() {
        val questions = QuestionProvider.getQuestionsForCategory("java")
        assertTrue(questions.all { it.category.isNotEmpty() })
    }
}
