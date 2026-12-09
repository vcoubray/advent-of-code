package fr.vco.aoc.y2026

import java.math.BigInteger
import java.math.BigInteger.ONE
import java.math.BigInteger.TWO

private val PART2_OFFSET = 100_000_000_000_000L.toBigInteger()
private val HEIGHT = 8.toBigInteger()

fun main() {
    val input = readLines("Day08")
    val seed = input.first().split(": ").last()
    val (start, length) = input.drop(1).map { it.split(": ").last().toLong() }

    val passwordRange = (start - 1..<start + length - 1)
    println("Part 1 : ${passwordRange.joinToString("") { "${findLetter(seed, it.toBigInteger())}" }}")
    println("Part 2 : ${passwordRange.joinToString("") { "${findLetter(seed, it.toBigInteger() + PART2_OFFSET)}" }}")
}

fun findLetter(seed: String, index: BigInteger): Char {
    val seedLength = seed.length.toBigInteger()
    if (index < seedLength) {
        return seed[index.toInt()]
    }

    val step = (-ONE + (ONE + HEIGHT * (index - seedLength)).sqrt()) / TWO + ONE
    val stepSize = (step * (step + ONE)) / TWO + seedLength
    val id = stepSize - index - ONE
    return findLetter(seed, step + id - ONE)
}
