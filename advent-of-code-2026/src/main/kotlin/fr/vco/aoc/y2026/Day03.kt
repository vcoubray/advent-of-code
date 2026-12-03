package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day03")

    val trees = input.flatMapIndexed { y, line ->
        line.mapIndexedNotNull { x, c -> if (c == '#') Position(x, y) else null }
    }

    println("Part 1 : ${trees.countSquare(::straitSquares)}")
    println("Part 2 : ${trees.countSquare(::allSquares)}")
}

data class Position(val x: Int, val y: Int) {
    operator fun plus(other: Position) = Position(x + other.x, y + other.y)
    operator fun minus(other: Position) = Position(x - other.x, y - other.y)
    fun rotate90() = Position(-y, x)
}

fun List<Position>.isSquare(a: Position, b: Position): Boolean {
    val vector = (b - a).rotate90()
    val c = a + vector
    val d = b + vector
    return c in this && d in this
}

fun List<Position>.countSquare(predicate : (a: Position, b:Position) -> Boolean): Int {
    return this.sumOf { tree ->
        this.filter { predicate(it, tree) }
            .count { isSquare(tree, it) }
    }
}

fun straitSquares(a: Position, b: Position) = a.y == b.y && a.x > b.x
fun allSquares(a: Position, b: Position) = a.y <= b.y && a.x > b.x