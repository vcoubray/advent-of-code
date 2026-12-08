package fr.vco.aoc.y2026

fun main(){
    val input = readLines("Day08")
    val seed = input.first().split(": ").last()
    val (start, length) = input.drop(1).map{it.split(": ").last().toInt()}

    var password = seed
    var step = 0
    while (password.length < start + length) {

        password += password.substring(step, step + step+1).reversed()
        step++
    }

    println("Part 1 : ${password.substring(start-1, start + length-1)}")
}