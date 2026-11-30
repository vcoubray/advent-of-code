package fr.vco.aoc.y2026

import java.io.File

private fun String.getInputFile() = File("advent-of-code-2026/src/main/resources/inputs", "$this.txt")
fun readLines(fileName: String) = fileName.getInputFile().readLines()