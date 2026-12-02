package fr.vco.aoc.y2026

const val PATTERN = "roygbv"
const val START = 'r'

fun main() {
    val input = readLines("Day02").first()

    val distances = PATTERN.flatMapIndexed { i, start ->
        PATTERN.mapIndexed { j, end ->
            "$start$end" to ((j - i).mod(6)).let { if (it == 0) 6 else it }
        }
    }.toMap()

    println("Part 1 : ${totalSteps(input, distances)}")
    println("Part 2 : ${longestPath(input, distances)}")
}

fun totalSteps(path: String, distances: Map<String, Int>) = "$START$path".windowed(2).sumOf { step -> distances[step] ?: 0 }

fun longestPath(initialPath: String, distances: Map<String, Int>): Int {
    val availableWaypoints = initialPath.groupingBy { it }.eachCount().toMutableMap()

    var waypoint = START
    var sum = 0
    while (availableWaypoints.isNotEmpty()) {
        val end = availableWaypoints.keys.maxBy { distances["${waypoint}$it"]!! }
        sum += (distances["${waypoint}$end"] ?: 0)
        sum += 6 * (availableWaypoints[end]!!-1)

        availableWaypoints.remove(end)
        waypoint = end
    }
    return sum
}