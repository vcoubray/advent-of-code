package fr.vco.aoc.y2026

import java.io.File
import kotlin.math.absoluteValue

private fun String.getInputFile() = File("advent-of-code-2026/src/main/resources/inputs", "$this.txt")
fun readLines(fileName: String) = fileName.getInputFile().readLines()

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