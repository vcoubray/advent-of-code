package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day04")

    println("Part 1 : ${input.sumOf(::computeMinimalCost)}")
    println("Part 2 : ${input.joinToString("").let(::computeMinimalCost)}")
}

private fun computeMinimalCost(barcode: String): Int {
    return (1 ..barcode.length).first { i -> isValidInstructionSize(barcode,i) }
}

private fun isValidInstructionSize(barcode: String, size: Int): Boolean {
    if (size == barcode.length) return true
    val subs = barcode.chunked(size)
    return (0 until size).all { i ->
        subs.map{sub -> sub.getOrNull(i) ?: '?' }
            .toSet()
            .filterNot { it == '?' }
            .size <= 1
    }

}


