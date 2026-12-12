package fr.vco.aoc.y2026

import kotlin.math.absoluteValue

fun main() {
    val input = readLines("Day07")

    val system = LinearSystem(input.map(LinearEquation::parse))
    system.resolve()

    println("Part 1 : ${system.getPosition("SHOVEL")}")
    println("Part 2 : ${system.getPosition("X")}")
}


private data class Fraction(val num: Long, val den: Long) {
    companion object {
        val ONE = Fraction(1, 1)
        val TWO = Fraction(2, 1)
        val ZERO = Fraction(0, 1)
    }

    operator fun div(divider: Fraction) = Fraction(num * divider.den, den * divider.num).reduced()
    operator fun times(factor: Fraction) = Fraction(num * factor.num, den * factor.den).reduced()
    operator fun unaryMinus() = Fraction(-num, den)
    operator fun minus(other: Fraction) = Fraction(num * other.den - other.num * den, den * other.den).reduced()
    operator fun compareTo(other: Fraction) = (num * other.den).compareTo(other.num * den)

    fun reduced(): Fraction {
        if (num < 0 && den < 0) return Fraction(-num, -den).reduced()
        val pgcd = pgcd(num.absoluteValue, den.absoluteValue)
        return if (pgcd != 0L) Fraction(num / pgcd, den / pgcd) else this
    }

    fun abs() = Fraction(num.absoluteValue, den.absoluteValue)

    fun isNotZero() = num != 0L

    fun toInt() : Int {
        require(den == 1L)
        return num.toInt()
    }
    override fun toString() = "($num/$den)"
}

private fun Int.toFraction() = Fraction(this.toLong(), 1L)


private data class PositionFrac(val x: Fraction, val y: Fraction) {
    operator fun minus(other: PositionFrac) = PositionFrac(x - other.x, y - other.y)
    operator fun div(divider: Fraction) = PositionFrac(x / divider, y / divider)
    operator fun times(factor: Fraction) = PositionFrac(x * factor, y * factor)
}

private fun Position.toFrac() = PositionFrac(x.toFraction(), y.toFraction())
private fun PositionFrac.toIntPosition() = Position(x.toInt(), y.toInt())

private data class LinearEquation(val factors: Map<String, Fraction>, val position: PositionFrac) {
    companion object {
        fun parse(line: String): LinearEquation {
            val (id, instruction) = line.split(" is ")
            return when {
                instruction.startsWith("at") -> at(id, instruction)
                instruction.startsWith("between") -> between(id, instruction)
                else -> from(id, instruction)
            }
        }

        private fun at(id: String, instruction: String) = LinearEquation(
            mapOf(id to 1.toFraction()),
            Position.parse(instruction.removePrefix("at ")).toFrac()
        )

        private fun between(id: String, instruction: String) = instruction.removePrefix("between ").split(" and ")
            .let { (a, b) ->
                LinearEquation(
                    mapOf(
                        id to Fraction.TWO,
                        a to -Fraction.ONE,
                        b to -Fraction.ONE
                    ),
                    Position(0, 0).toFrac()
                )
            }

        private fun from(id: String, instruction: String) = instruction.split(" from ").let { (pos, start) ->
            LinearEquation(
                mapOf(
                    id to Fraction.ONE,
                    start to -Fraction.ONE
                ),
                Position.parse(pos).toFrac()
            )
        }

    }

    operator fun minus(equation: LinearEquation) = LinearEquation(
        factors = (factors.keys + equation.factors.keys).associateWith { f -> getFactor(f) - equation.getFactor(f) },
        position = position - equation.position
    )

    operator fun div(divider: Fraction) = LinearEquation(
        factors = factors.mapValues { (_, f) -> f / divider },
        position = position / divider
    )

    operator fun times(factor: Fraction) = LinearEquation(
        factors = factors.mapValues { (_, f) -> f * factor },
        position = position * factor
    )

    fun getFactor(variable: String) = factors[variable] ?: Fraction.ZERO
}

private class LinearSystem(equations: List<LinearEquation>) {
    val columns = equations.flatMap { (factors, _) -> factors.keys }.toSet()
    val matrix = equations.toMutableList()

    fun resolve() {
        var r = 0
        for (j in columns) {
            var k = r
            var max = Fraction.ZERO
            for (i in r..<matrix.size) {
                if (matrix[i].getFactor(j).abs() > max) {
                    max = matrix[i].getFactor(j).abs()
                    k = i
                }
            }
            if (matrix[k].getFactor(j).isNotZero()) {
                matrix[k] = matrix[k] / matrix[k].getFactor(j)
                if (k != r) {
                    val temp = matrix[k]
                    matrix[k] = matrix[r]
                    matrix[r] = temp
                }

                for (i in matrix.indices) {
                    if (i != r) {
                        matrix[i] = matrix[i] - (matrix[r] * matrix[i].getFactor(j))
                    }
                }
                r++

            }
        }
    }

    fun getPosition(id: String): Position {
        return matrix.first { it.getFactor(id).isNotZero() }.position.toIntPosition()
    }
}
