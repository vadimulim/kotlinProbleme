package com.example.mathtasks.utils

import java.util.Locale
import kotlin.math.abs
import kotlin.math.sqrt

object ValidationUtils {

    /**
     * Форматирует вещественное число.
     * Если число целое, выводит его без десятичной части.
     * Иначе округляет максимум до 4 знаков после запятой с удалением лишних нулей.
     */
    fun formatNumber(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            String.format(Locale.US, "%.4f", value)
                .trimEnd('0')
                .trimEnd('.')
        }
    }

    // --- Задача 1: Квадратное уравнение ---
    sealed class QuadraticResult {
        data class TwoRoots(val count: Int = 2, val d: Double) : QuadraticResult()
        data class OneRoot(val count: Int = 1, val d: Double) : QuadraticResult()
        data class ZeroRoots(val count: Int = 0, val d: Double) : QuadraticResult()
        data class LinearOneRoot(val count: Int = 1) : QuadraticResult()
        data class InfiniteRoots(val count: Int = Int.MAX_VALUE) : QuadraticResult()
        data class LinearNoRoots(val count: Int = 0) : QuadraticResult()
    }

    fun solveQuadratic(a: Double, b: Double, c: Double): QuadraticResult {
        val eps = 1e-12
        if (abs(a) < eps) {
            return if (abs(b) < eps) {
                if (abs(c) < eps) QuadraticResult.InfiniteRoots() else QuadraticResult.LinearNoRoots()
            } else {
                QuadraticResult.LinearOneRoot()
            }
        }

        val d = b * b - 4 * a * c
        return when {
            d > eps -> QuadraticResult.TwoRoots(d = d)
            abs(d) <= eps -> QuadraticResult.OneRoot(d = d)
            else -> QuadraticResult.ZeroRoots(d = d)
        }
    }

    // --- Задача 2: Оценка ---
    fun getGradeNotation(grade: Int): String? {
        return when (grade) {
            1 -> "1 — плохо (неудовлетворительно)"
            2 -> "2 — неудовлетворительно"
            3 -> "3 — удовлетворительно"
            4 -> "4 — хорошо"
            5 -> "5 — отлично"
            else -> null
        }
    }

    // --- Задача 3: Биквадратное уравнение ---
    sealed class BiquadraticResult {
        data class Success(val minRoot: Double, val allRoots: List<Double>) : BiquadraticResult()
        object NoRealRoots : BiquadraticResult()
        object InfiniteRoots : BiquadraticResult()
    }

    fun solveBiquadraticSmallestRoot(a: Double, b: Double, c: Double): BiquadraticResult {
        val eps = 1e-12

        if (abs(a) < eps) {
            if (abs(b) < eps) {
                return if (abs(c) < eps) BiquadraticResult.InfiniteRoots else BiquadraticResult.NoRealRoots
            }
            val y = -c / b
            if (y < -eps) return BiquadraticResult.NoRealRoots
            val safeY = if (y < 0) 0.0 else y
            val r = sqrt(safeY)
            val roots = listOf(-r, r).distinct()
            return BiquadraticResult.Success(roots.minOrNull()!!, roots)
        }

        val d = b * b - 4 * a * c
        if (d < -eps) return BiquadraticResult.NoRealRoots

        val safeD = if (d < 0) 0.0 else d
        val y1 = (-b - sqrt(safeD)) / (2 * a)
        val y2 = (-b + sqrt(safeD)) / (2 * a)

        val roots = mutableListOf<Double>()
        for (y in listOf(y1, y2)) {
            if (y >= -eps) {
                val safeY = if (y < 0) 0.0 else y
                val sqrtY = sqrt(safeY)
                roots.add(-sqrtY)
                roots.add(sqrtY)
            }
        }

        if (roots.isEmpty()) return BiquadraticResult.NoRealRoots
        val distinctRoots = roots.distinct().sorted()
        return BiquadraticResult.Success(distinctRoots.first(), distinctRoots)
    }

    // --- Задача 4: Возраст ---
    fun formatAge(n: Int): String {
        require(n in 1..199) { "Возраст должен быть от 1 до 199" }
        val rem100 = n % 100
        val rem10 = n % 10

        val word = if (rem100 in 11..14) {
            "лет"
        } else {
            when (rem10) {
                1 -> "год"
                2, 3, 4 -> "года"
                else -> "лет"
            }
        }
        return "$n $word"
    }

    // --- Задача 5: Путник ---
    fun timeToHalfDistance(
        t1: Double, v1: Double,
        t2: Double, v2: Double,
        t3: Double, v3: Double
    ): Double {
        val s1 = t1 * v1
        val s2 = t2 * v2
        val s3 = t3 * v3

        val totalDistance = s1 + s2 + s3
        val halfDistance = totalDistance / 2.0

        return when {
            halfDistance <= s1 -> {
                if (v1 > 0) halfDistance / v1 else 0.0
            }
            halfDistance <= s1 + s2 -> {
                t1 + (halfDistance - s1) / v2
            }
            else -> {
                t1 + t2 + (halfDistance - s1 - s2) / v3
            }
        }
    }

    // --- Задача 6: Шахматы ---
    data class ChessThreatResult(val code: Int, val description: String)

    fun checkChessThreat(xKing: Int, yKing: Int, xRook1: Int, yRook1: Int, xRook2: Int, yRook2: Int): ChessThreatResult {
        val attack1 = (xKing == xRook1 || yKing == yRook1)
        val attack2 = (xKing == xRook2 || yKing == yRook2)

        return when {
            attack1 && attack2 -> ChessThreatResult(3, "3 — угрожают обе ладьи")
            attack1 -> ChessThreatResult(1, "1 — угрожает первая ладья")
            attack2 -> ChessThreatResult(2, "2 — угрожает вторая ладья")
            else -> ChessThreatResult(0, "0 — король в безопасности")
        }
    }
}
