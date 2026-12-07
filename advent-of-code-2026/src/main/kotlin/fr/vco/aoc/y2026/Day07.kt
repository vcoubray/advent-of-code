package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day07")

    LocationInstruction.instructions = input.map { it.split(" is ") }
        .associate { (id, instruction) -> id to LocationInstruction.fromInput(instruction) }

    println("Part 1 : ${LocationInstruction.getPosition("SHOVEL")}")
    println("Part 2 : ${LocationInstruction.getPosition("X")}")

}

sealed interface LocationInstruction {

    companion object {

        lateinit var instructions: Map<String, LocationInstruction>

        fun fromInput(input: String): LocationInstruction {

            return when {
                input.startsWith("at") -> At(Position.parse(input.removePrefix("at ")))
                input.startsWith("between") -> input.removePrefix("between ").split(" and ")
                    .let { (a, b) -> Between(a, b) }

                else -> input.split(" from ").let { (pos, id) ->
                    From(id, Position.parse(pos))
                }
            }
        }

        fun getPosition(target: String) =
            instructions[target]?.computePosition() ?: throw IllegalArgumentException("No instuction found for $target")
    }

    fun computePosition(): Position

    private data class At(val position: Position) : LocationInstruction {
        override fun computePosition() = position
    }

    private data class From(val start: String, val position: Position) : LocationInstruction {
        override fun computePosition() = getPosition(start) + position
    }

    private data class Between(val start: String, val end: String) : LocationInstruction {
        override fun computePosition() =
            (getPosition(start) + getPosition(end)) / 2
    }


}