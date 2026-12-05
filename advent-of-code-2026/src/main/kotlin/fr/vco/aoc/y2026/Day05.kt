package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day05").first()
    val buttons = input.split(" ")
        .map { it.removePrefix("[").removeSuffix("]") }
        .map(Button::fromLabel)

    println("Part 1 : ${dfs(0, buttons, 3)}")
    println("Part 2 : ${dfs(0, buttons)}")
}

private fun dfs(start: Long, buttons: List<Button>, depth: Int? = null): Long {
    val toVisit = ArrayDeque<Long>().apply { add(start) }
    val visited = mutableMapOf(start to 0)

    while (toVisit.isNotEmpty()) {
        val cur = toVisit.removeLast()
        if( depth != null && visited[cur]!! >= depth ) continue
        buttons.map { it.push(cur) }
            .filter { it < 10_000 }
            .filterNot { it in visited }
            .forEach {
                toVisit.add(it)
                visited[it] = visited[cur]!! + 1
            }

    }
    return visited.keys.sum()
}

private sealed interface Button {
    companion object {
        fun fromLabel(label: String): Button {
            return when {
                label.matches("""^\d+$""".toRegex()) -> Append(label.toLong())
                label.matches("""^\*\d+$""".toRegex()) -> Multiply(label.drop(1).toLong())
                label.matches("""^/\d+$""".toRegex()) -> Divide(label.drop(1).toLong())
                label.matches("""^\d+->\d+$""".toRegex()) -> label.split("->").let { (old, new) -> Replace(old, new) }
                label.matches("""^oct$""".toRegex()) -> Octal
                label.matches("""^bksp$""".toRegex()) -> Bksp
                else -> throw IllegalArgumentException("Unknown label : $label")
            }
        }
    }

    fun push(value: Long): Long

    data class Append(val value: Long) : Button {
        override fun push(value: Long) = "$value${this.value}".toLong()
    }

    data class Multiply(val multiplier: Long) : Button {
        override fun push(value: Long) = value * multiplier
    }

    data class Divide(val divider: Long) : Button {
        override fun push(value: Long) = value / divider
    }

    data class Replace(val oldValue: String, val newValue: String) : Button {
        override fun push(value: Long) = "$value".replace(oldValue, newValue).toLong()
    }

    data object Octal : Button {
        override fun push(value: Long) = value.toString(8).toLong()
    }

    data object Bksp : Button {
        override fun push(value: Long) = value / 10L
    }

}