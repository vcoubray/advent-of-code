package fr.vco.aoc.y2026

import kotlin.math.absoluteValue

fun main() {
    val input = readLines("Day06")
    val lights = GridLights(input)

    println("Part 1 : ${lights.getCenter()}")
    println("Part 2 : ${lights.triangulate(2026).let { (x, y) -> "$x,$y" }}")
}

private class GridLights(input: List<String>) {

    companion object {
        val REFERENCE_LIGHTS = mapOf(
            1 to Position(47, 30),
            2 to Position(29, 59),
            3 to Position(56, 35),
        )
    }

    private val lights: Map<Int, Set<Int>>

    init {
        val grid = HashMap<Int, MutableSet<Int>>()
        input.map { line ->
            val (id, neighbors) = line.split("-")
            id.toInt() to neighbors.split(",").map { it.toInt() }
        }.forEach { (id, neighbors) ->
            grid.computeIfAbsent(id) { mutableSetOf() }.addAll(neighbors)
            neighbors.forEach { nId -> grid.computeIfAbsent(nId) { mutableSetOf() }.add(id) }
        }
        lights = grid.map { (id, neighbors) -> id to neighbors.toSet() }.toMap()
    }

    private val corners = lights.filter { (_, neighbors) -> neighbors.size == 2 }.keys

    private fun distances(start: Int) = distances(setOf(start))

    private fun distances(starts: Set<Int>): Map<Int, Int> {
        val toVisit = ArrayDeque<Int>().apply { addAll(starts) }
        val visited = starts.associateWith { 0 }.toMutableMap()

        while (toVisit.isNotEmpty()) {
            val cur = toVisit.removeFirst()
            lights[cur]!!.filterNot { it in visited }
                .forEach {
                    toVisit.add(it)
                    visited[it] = visited[cur]!! + 1
                }
        }
        return visited
    }

    fun getCenter(): Int = distances(corners).maxBy { (_, d) -> d }.key

    fun triangulate(target: Int): Position {
        //Triangulate Corners Position First
        val cornersPositions = corners.associateWith { triangulate(it, REFERENCE_LIGHTS) }

        // Triangulate the target with the corners as reference
        return triangulate(target, cornersPositions)
    }

    private fun triangulate(target: Int, refPositions: Map<Int, Position>): Position {
        val distances = distances(target)

        val (refId, refPos) = refPositions.minBy { (id, _) -> distances[id]!! }
        val d = distances[refId]!!
        return (-d..d).flatMap { x ->
            listOf(
                Position(x + refPos.x, d - x.absoluteValue + refPos.y),
                Position(x + refPos.x, x.absoluteValue - d + refPos.y)
            )
        }.first { refPositions.all { (id, pos) -> distances[id]!! == pos.distanceManhattan(it) } }
    }
}
