package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day07")

    LocationInstruction.init(input)

    println("Part 1 : ${LocationInstruction.getPosition("SHOVEL")}")
    println("Part 2 : ${LocationInstruction.getPosition("X")}")
}


sealed class LocationInstruction(val id: String) {

    companion object {

        lateinit var instructions: Map<String, List<LocationInstruction>>
        val positions = hashMapOf<String, Position?>()
        fun init(input: List<String>) {
            instructions = input.flatMap(::fromInput)
                .groupBy { it.id }
        }

        fun fromInput(input: String): List<LocationInstruction> {
            val (id, instruction) = input.split(" is ")

            return when {
                instruction.startsWith("at") -> listOf(At(id, Position.parse(instruction.removePrefix("at "))))
                instruction.startsWith("between") -> instruction.removePrefix("between ").split(" and ")
                    .let { (a, b) ->
                        listOf(
                            Between(id, a, b),
                            ReverseBetween(a, b, id),
                            ReverseBetween(b, a, id),
                        )
                    }

                else -> instruction.split(" from ").let { (pos, start) ->
                    val position = Position.parse(pos)
                    listOf(
                        From(id, start, position),
                        From(start, id, -position)
                    )
                }
            }
        }

        fun getPosition(target: String): Position? {
            if (positions.containsKey(target)) return positions[target]
            positions[target] = null
            for (instruction in instructions[target]!!) {
                val position = instruction.computePosition()
                if (position != null) {
                    positions[target] = position
                    return position
                }
            }
            positions.remove(target)
            return null
        }

    }

    abstract fun computePosition(): Position?

    private class At(id: String, val position: Position) : LocationInstruction(id) {
        override fun computePosition() = position
    }

    private class From(id: String, val start: String, val position: Position) : LocationInstruction(id) {
        override fun computePosition() = getPosition(start)?.plus(position)
    }

    private class Between(id: String, val start: String, val end: String) : LocationInstruction(id) {
        override fun computePosition(): Position? {
            val posStart = getPosition(start) ?: return null
            val posEnd = getPosition(end) ?: return null
            return (posStart + posEnd) / 2
        }
    }

    private class ReverseBetween(id: String, val start: String, val middle: String) : LocationInstruction(id) {
        override fun computePosition(): Position? {
            val posStart = getPosition(start) ?: return null
            val posMiddle = getPosition(middle) ?: return null
            return (posMiddle * 2) - posStart
        }
    }

}