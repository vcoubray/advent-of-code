package fr.vco.aoc.y2026

import java.io.File
import kotlin.math.absoluteValue
import kotlin.math.max
import kotlin.math.min

private fun String.getInputFile() = File("advent-of-code-2026/src/main/resources/inputs", "$this.txt")
fun readLines(fileName: String) = fileName.getInputFile().readLines()

inline fun List<String>.split(predicate: (String) -> Boolean): List<List<String>> {
    val list = mutableListOf(mutableListOf<String>())
    this.forEach {
        if (predicate(it)) list.add(mutableListOf())
        else list.last().add(it)
    }
    return list
}

data class Position(val x: Int, val y: Int) {

    companion object {
        fun parse(input: String) = input.split(",").let{(x,y) -> Position(x.toInt(),y.toInt())}
    }

    operator fun plus(other: Position) = Position(x + other.x, y + other.y)
    operator fun minus(other: Position) = Position(x - other.x, y - other.y)
    operator fun unaryMinus() = Position(-x, -y)
    operator fun div(divider: Int) = Position(x / divider, y / divider)
    operator fun times(factor: Int) = Position(x * factor, y * factor)
    fun distanceManhattan(other: Position): Int = (x - other.x).absoluteValue + (y - other.y).absoluteValue

    override fun toString(): String = "$x,$y"
}

fun pgcd(a: Long, b: Long): Long {
    if (a == 0L && b == 0L) return 0
    var max = max(a, b)
    var min = min(a, b)

    while (min != 0L) {
        val tmp = min
        min = max % min
        max = tmp
    }
    return max
}
