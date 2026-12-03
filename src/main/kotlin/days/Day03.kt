package com.shykial.days

import com.shykial.utils.Coordinates
import com.shykial.utils.readInputLines
import kotlin.math.ceil
import kotlin.math.floor

object Day03 {
    fun part1(input: List<String>): Int {
        val treesCoordinates = input.getTreesCoordinates().toSet()

        return treesCoordinates.sumOf { topLeft ->
            treesCoordinates
                .filter { it.y > topLeft.y && it.x > topLeft.x && (it.y - topLeft.y == it.x - topLeft.x) }
                .count { bottomRight ->
                    Coordinates(topLeft.y, bottomRight.x) in treesCoordinates &&
                        Coordinates(bottomRight.y, topLeft.x) in treesCoordinates
                }
        }
    }

    fun part2(input: List<String>): Int {
        val treesCoordinates = input.getTreesCoordinates().toSet()

        return treesCoordinates.sumOf { topLeft ->
            treesCoordinates.filter { it.y > topLeft.y && it.x >= topLeft.x }
                .count { bottomRight ->
                    val middleY = (bottomRight.y + topLeft.y) / 2.0
                    val middleX = (bottomRight.x + topLeft.x) / 2.0
                    val yOffset = (bottomRight.y - topLeft.y) / 2.0
                    val xOffset = (bottomRight.x - topLeft.x) / 2.0

                    val topRight = Coordinates(
                        y = (middleY - xOffset).toIntIfWholeNumber() ?: -1,
                        x = (middleX + yOffset).toIntIfWholeNumber() ?: -1,
                    )
                    val bottomLeft = Coordinates(
                        y = (middleY + xOffset).toIntIfWholeNumber() ?: -1,
                        x = (middleX - yOffset).toIntIfWholeNumber() ?: -1,
                    )
                    topRight in treesCoordinates && bottomLeft in treesCoordinates
                }
        }
    }

    private fun List<String>.getTreesCoordinates() = flatMapIndexed { y, line ->
        line.mapIndexedNotNull { x, ch -> Coordinates(y, x).takeIf { ch == '#' } }
    }

    private fun Double.toIntIfWholeNumber() = if (floor(this) == ceil(this)) toInt() else null
}

fun main() {
    val input = readInputLines("Day03")
    println("part1: ${Day03.part1(input)}")
    println("part2: ${Day03.part2(input)}")
}
