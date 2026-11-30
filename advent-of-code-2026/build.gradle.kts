plugins {
    kotlin("jvm") version "2.4.21"
}

configure<Aoc_inputs_gradle.AocExtension> {
    year = 2026
    maxDay = 12
}