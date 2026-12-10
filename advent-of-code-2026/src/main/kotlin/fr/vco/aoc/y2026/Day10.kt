package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day10")

    val regions = input.split { it.isBlank() }
        .map { CrystalRegion.fromInput(it) }

    println("Part 1: ${regions.map { it.computeSafeTime() }.reduce { x, y -> x * y }}")

}


private class CrystalRegion(val grid: List<List<Int>>, val robots: List<Int>, val shelters: List<Int>) {

    companion object {

        private val directions = listOf(
            Position(0, 1),
            Position(0, -1),
            Position(1, 0),
            Position(-1, 0),
        )

        fun fromInput(input: List<String>): CrystalRegion {
            val width = input.first().length

            val robots = mutableListOf<Int>()
            val shelters = mutableListOf<Int>()

            val grid = input.flatMapIndexed { y, line ->
                line.mapIndexed { x, cell ->
                    val pos = Position(x, y)
                    if (cell == '@') robots.add(pos.toIndex(width))
                    if (cell == 'S') shelters.add(pos.toIndex(width))
                    directions.map { pos + it }.filterNot { (input.getOrNull(y)?.getOrNull(x) ?: '#') == '#' }
                        .map { it.toIndex(width) }
                }
            }
            return CrystalRegion(grid, robots, shelters)
        }

        private fun Position.toIndex(width: Int) = y * width + x
    }

    fun computeSafeTime() = robots.sumOf { computeDistanceToShelters(it) }

    fun computeDistanceToShelters(start: Int): Long {
        val toVisit = ArrayDeque<Int>().apply { add(start) }
        val visited = hashMapOf(start to 0L)

        while (toVisit.isNotEmpty()) {
            val cur = toVisit.removeFirst()
            val dist = visited[cur] ?: 0L
            if (cur in shelters) return dist

            grid[cur].filterNot { it in visited }
                .forEach {
                    toVisit.add(it)
                    visited[it] = dist + 1
                }
        }
        return -1 //Should not happen
    }
}

