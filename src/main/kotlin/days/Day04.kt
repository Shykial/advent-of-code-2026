package com.shykial.days

import com.shykial.utils.readInputLines

object Day04 {
    fun part1(input: List<String>): Int = input.sumOf { calculateShortestInstructionLength(it) }

    fun part2(input: List<String>): Int = calculateShortestInstructionLength(input.joinToString(""))

    private fun calculateShortestInstructionLength(line: String): Int {
        fun isInstructionPossible(instructionLength: Int): Boolean {
            val knownChars = line.take(instructionLength).toCharArray()
            return line
                .chunkedSequence(instructionLength)
                .drop(1)
                .all { chunk ->
                    chunk.indices.all { index ->
                        val knownChar = knownChars[index]
                        val newChar = chunk[index]
                        if (knownChar == '?' && newChar != '?') knownChars[index] = newChar
                        newChar == '?' || knownChar == '?' || newChar == knownChar
                    }
                }
        }

        return (1..line.length).first { isInstructionPossible(it) }
    }
}

fun main() {
    val input = readInputLines("Day04")
    println("part1: ${Day04.part1(input)}")
    println("part2: ${Day04.part2(input)}")
}
