package fr.vco.aoc.y2026

fun main() {
    val input = readLines("Day11")
    val software = LogisticSoftware.createWith(input)
    println("Part 1 : ${software.execute(2026)}")

}

class LogisticSoftware(val instructions: List<Instruction>) {

    companion object {
        val ADD_INSTRUCTION_REGEX = """^acc \+ (-?\d+)$""".toRegex()
        val SUBTRACT_INSTRUCTION_REGEX = """^(-?\d+) - acc$""".toRegex()
        val PREDICATE_REGEX = """^acc ([<>]) (-?\d+)$""".toRegex()

        fun createWith(instructions: List<String>): LogisticSoftware {

            val ins = instructions.map { instruction ->
                val ins = instruction.removePrefix("acc = ").split(" if ")
                val predicate: (Long) -> Boolean = if (ins.size == 2) {
                    val (symbol, value) = PREDICATE_REGEX.find(ins.last())!!.destructured

                    if (symbol == ">") {
                        { it > value.toLong() }
                    } else {
                        { it < value.toLong() }
                    }
                } else {
                    { true }
                }

                val addIns = ADD_INSTRUCTION_REGEX.find(ins.first())
                val subIns = SUBTRACT_INSTRUCTION_REGEX.find(ins.first())
                if (addIns != null) {
                    val (value) = addIns.destructured
                    Instruction.Add(value.toLong(), predicate)
                } else if (subIns != null) {
                    val (value) = subIns.destructured
                    Instruction.Subtract(value.toLong(), predicate)
                } else {
                    throw IllegalArgumentException("Unknown instruction: $instruction")
                }

            }
            return LogisticSoftware(ins)
        }
    }

    fun execute(initial: Long) = instructions.fold(initial) { acc, a -> a.process(acc) }

    sealed interface Instruction {

        fun process(accumulator: Long): Long

        class Add(val value: Long, val predicate: (Long) -> Boolean = { true }) : Instruction {
            override fun process(accumulator: Long) = if (predicate(accumulator)) accumulator + value else accumulator
        }

        class Subtract(val value: Long, val predicate: (Long) -> Boolean = { true }) : Instruction {
            override fun process(accumulator: Long) = if (predicate(accumulator)) value - accumulator else accumulator
        }
    }

}