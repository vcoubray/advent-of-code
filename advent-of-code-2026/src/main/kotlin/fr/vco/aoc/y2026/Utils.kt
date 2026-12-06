package fr.vco.aoc.y2026

import java.io.File
import kotlin.math.absoluteValue

private fun String.getInputFile() = File("advent-of-code-2026/src/main/resources/inputs", "$this.txt")
fun readLines(fileName: String) = fileName.getInputFile().readLines()

data class Position(val x: Int, val y: Int) {
    operator fun plus(other: Position) = Position(x + other.x, y + other.y)
    operator fun minus(other: Position) = Position(x - other.x, y - other.y)
    fun distanceManhattan(other: Position): Int = (x - other.x).absoluteValue + (y - other.y).absoluteValue
}