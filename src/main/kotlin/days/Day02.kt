package com.shykial.days

import com.shykial.utils.groupByCount
import com.shykial.utils.readInput

object Day02 {
    private const val WAYPOINTS = "roygbv"

    fun part1(input: String): Int = input.fold('r' to 0) { (current, acc), waypoint ->
        waypoint to acc + distanceBetween(current, waypoint)
    }.second

    fun part2(input: String): Int {
        val grouped = ("r$input").groupByCount()

        fun maxDistanceBetweenDifferentLetters(distance: Int, currentLetter: Char, lettersLeft: Set<Char>): Int =
            lettersLeft.maxOfOrNull { letter ->
                maxDistanceBetweenDifferentLetters(
                    distance = distance + distanceBetween(currentLetter, letter),
                    currentLetter = letter,
                    lettersLeft = lettersLeft - letter,
                )
            } ?: distance

        return maxDistanceBetweenDifferentLetters(
            distance = 0,
            currentLetter = 'r',
            lettersLeft = grouped.keys - 'r',
        ) + grouped.values.sumOf { (it - 1) * WAYPOINTS.length }
    }

    private fun distanceBetween(first: Char, second: Char) =
        when {
            first == second -> WAYPOINTS.length
            else -> (WAYPOINTS.indexOf(second) - WAYPOINTS.indexOf(first)).mod(WAYPOINTS.length)
        }
}

fun main() {
    val input = readInput("Day02")
    println("part1: ${Day02.part1(input)}")
    println("part2: ${Day02.part2(input)}")
}
