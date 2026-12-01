package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day01")
        .map { it.toLong() }
        .groupingBy { it }.eachCount()
        .toList()
        .sortedBy { (_, count) -> count }
        .map { it.first }
    
    println("Part 1 : ${input.takeLast(3).fold(1L) { acc, a -> acc * a }}")
    println("Part 2 : ${input.take(3).fold(1L) { acc, a -> acc * a }}")
}