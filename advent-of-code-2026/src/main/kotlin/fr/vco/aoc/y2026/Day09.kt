package fr.vco.aoc.y2026

import kotlin.collections.mapIndexed

fun main() {
    val input = readLines("Day09")
    val motherBoard = input.map { it.toCharArray() }.toTypedArray()
    completeMotherBoard(motherBoard)

    println(motherBoard.joinToString("\n") { it.joinToString("") })
    println("Part 1 : ${cost(motherBoard)}")

}


enum class TraceNeighbour(val hash: Int, val pos: Position, val expected: String) {
    TOP(0x0001, Position(0, -1), "|F7"),
    RIGHT(0x0010, Position(1, 0), "-J7"),
    BOTTOM(0x0100, Position(0, 1), "|JL"),
    LEFT(0x1000, Position(-1, 0), "-FL")
}

enum class Trace(val hash: Int, val shape: Char, val timeCost: Int) {

    CORNER_BL(0x0011, 'L', 11),
    VERTICAL(0x0101, '|', 2),
    CORNER_BR(0x1001, 'J', 13),
    CORNER_TL(0x0110, 'F', 5),
    HORIZONTAL(0x1010, '-', 3),
    CORNER_TR(0x1100, '7', 7);

    companion object {
        private val mapHash = entries.associateBy { it.hash }
        private val mapShape = entries.associateBy { it.shape }
        fun findByHash(hash: Int) = mapHash[hash]
        fun findByShape(shape: Char) = mapShape[shape]
    }
}

fun completeMotherBoard(motherBoard: Array<CharArray>) {
    var completed = true
    motherBoard.forEachIndexed { y, line ->
        line.forEachIndexed { x, c ->
            if (c == '.') {
                val pos = Position(x, y)
                var hashTrace =
                    TraceNeighbour.entries.filter { t -> motherBoard[pos + t.pos]?.let { it in t.expected } ?: false }
                        .sumOf { it.hash }
                var trace = Trace.findByHash(hashTrace)

                if (trace == null) {
                    hashTrace += TraceNeighbour.entries.filter { t -> motherBoard[pos + t.pos] == '.' }
                        .sumOf { it.hash }
                    trace = Trace.findByHash(hashTrace)
                }
                if (trace != null) {
                    motherBoard[pos] = trace.shape
                    completed = false
                }
            }
        }
    }
    if(!completed) {
        completeMotherBoard(motherBoard)
    }
}

fun cost(motherBoard: Array<CharArray>): Long {
    return motherBoard.flatMapIndexed { y, line ->
        line.mapIndexed { x, c ->
            (Trace.findByShape(c)?.timeCost ?: 0) * (1 + y + x * 1000)
        }
    }.fold(0L) { a, b -> a + b }
}

operator fun Array<CharArray>.get(pos: Position): Char? = this.getOrNull(pos.y)?.getOrNull(pos.x)
operator fun Array<CharArray>.set(pos: Position, value: Char) {
    this[pos.y][pos.x] = value
}