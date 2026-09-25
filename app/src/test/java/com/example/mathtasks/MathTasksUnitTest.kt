package com.example.mathtasks

import com.example.mathtasks.utils.ValidationUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MathTasksUnitTest {

    @Test
    fun testFormatNumber() {
        assertEquals("5", ValidationUtils.formatNumber(5.0))
        assertEquals("5.1234", ValidationUtils.formatNumber(5.1234))
        assertEquals("5.1", ValidationUtils.formatNumber(5.1000))
    }

    @Test
    fun testTask1Quadratic() {
        val res1 = ValidationUtils.solveQuadratic(1.0, -3.0, 2.0)
        assertTrue(res1 is ValidationUtils.QuadraticResult.TwoRoots)

        val res2 = ValidationUtils.solveQuadratic(1.0, -2.0, 1.0)
        assertTrue(res2 is ValidationUtils.QuadraticResult.OneRoot)

        val res3 = ValidationUtils.solveQuadratic(1.0, 0.0, 4.0)
        assertTrue(res3 is ValidationUtils.QuadraticResult.ZeroRoots)

        val res4 = ValidationUtils.solveQuadratic(0.0, 2.0, -4.0)
        assertTrue(res4 is ValidationUtils.QuadraticResult.LinearOneRoot)

        val res5 = ValidationUtils.solveQuadratic(0.0, 0.0, 0.0)
        assertTrue(res5 is ValidationUtils.QuadraticResult.InfiniteRoots)
    }

    @Test
    fun testTask2GradeNotation() {
        assertEquals("5 — отлично", ValidationUtils.getGradeNotation(5))
        assertEquals("4 — хорошо", ValidationUtils.getGradeNotation(4))
        assertEquals("3 — удовлетворительно", ValidationUtils.getGradeNotation(3))
        assertEquals("2 — неудовлетворительно", ValidationUtils.getGradeNotation(2))
        assertEquals("1 — плохо (неудовлетворительно)", ValidationUtils.getGradeNotation(1))
        assertEquals(null, ValidationUtils.getGradeNotation(0))
        assertEquals(null, ValidationUtils.getGradeNotation(6))
    }

    @Test
    fun testTask3Biquadratic() {
        val res1 = ValidationUtils.solveBiquadraticSmallestRoot(1.0, -5.0, 4.0)
        assertTrue(res1 is ValidationUtils.BiquadraticResult.Success)
        assertEquals(-2.0, (res1 as ValidationUtils.BiquadraticResult.Success).minRoot, 1e-6)

        val res2 = ValidationUtils.solveBiquadraticSmallestRoot(1.0, 2.0, 1.0)
        assertTrue(res2 is ValidationUtils.BiquadraticResult.NoRealRoots)
    }

    @Test
    fun testTask4FormatAge() {
        assertEquals("1 год", ValidationUtils.formatAge(1))
        assertEquals("2 года", ValidationUtils.formatAge(2))
        assertEquals("5 лет", ValidationUtils.formatAge(5))
        assertEquals("11 лет", ValidationUtils.formatAge(11))
        assertEquals("21 год", ValidationUtils.formatAge(21))
        assertEquals("101 год", ValidationUtils.formatAge(101))
        assertEquals("112 лет", ValidationUtils.formatAge(112))
    }

    @Test
    fun testTask5TimeToHalfDistance() {
        assertEquals(4.0, ValidationUtils.timeToHalfDistance(2.0, 10.0, 3.0, 20.0, 1.0, 40.0), 1e-6)
        assertEquals(1.2, ValidationUtils.timeToHalfDistance(2.0, 50.0, 1.0, 10.0, 1.0, 10.0), 1e-6)
    }

    @Test
    fun testTask6ChessThreat() {
        assertEquals(0, ValidationUtils.checkChessThreat(5, 4, 1, 1, 8, 8).code)
        assertEquals(1, ValidationUtils.checkChessThreat(5, 4, 5, 1, 1, 8).code)
        assertEquals(2, ValidationUtils.checkChessThreat(5, 4, 1, 1, 5, 8).code)
        assertEquals(3, ValidationUtils.checkChessThreat(5, 4, 5, 1, 1, 4).code)
    }
}
