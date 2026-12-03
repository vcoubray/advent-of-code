package fr.vco.aoc.y2026

import kotlin.math.min

fun main() {
    val input = readLines("Day03")

    println("Part 1 : ${input.countSquare()}")
}


fun List<String>.isSquare(x: Int, y: Int, size: Int) =
    this[y][x] == '#' &&
            this[y][x + size] == '#' &&
            this[y + size][x] == '#' &&
            this[y + size][x + size] == '#'


fun List<String>.countSquare() : Int {
    var count = 0

    for (x in 0 until size - 1) {
        for (y in 0 until size - 1) {
            val sizeMax = min(size-1-x, size-1-y)
            for (size in 1..sizeMax)
            if(isSquare(x, y, size)) {
                count++
            }
        }
    }
    return count
}