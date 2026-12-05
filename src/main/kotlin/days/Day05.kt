package com.shykial.days

import com.shykial.utils.readInput

private fun interface LongOp : (Long) -> Long

object Day05 {
    fun part1(input: String): Long {
        val operations = parseInput(input)
        val numbersSeen = mutableSetOf<Long>()

        fun recurseButtonClicks(acc: Long, clickedTimes: Int) {
            numbersSeen += acc
            if (clickedTimes == 3) return
            operations.forEach { operation ->
                recurseButtonClicks(operation(acc), clickedTimes + 1)
            }
        }
        recurseButtonClicks(0, 0)
        return numbersSeen.sum()
    }

    fun part2(input: String): Long {
        val operations = parseInput(input)
        val numbersSeen = mutableSetOf<Long>()

        fun recurseButtonClicks(acc: Long) {
            if (!numbersSeen.add(acc)) return
            numbersSeen += acc
            operations.forEach { operation ->
                val result = operation(acc).takeIf { it < 10_000L } ?: acc
                recurseButtonClicks(result)
            }
        }
        recurseButtonClicks(0)
        return numbersSeen.sum()
    }

    private fun parseInput(input: String): List<LongOp> =
        input
            .split(" ")
            .map { parseOperation(it.drop(1).dropLast(1)) }

    private fun parseOperation(string: String): LongOp = when {
        '*' in string -> {
            val number = string.drop(1).toLong()
            LongOp { it * number }
        }

        '/' in string -> {
            val number = string.drop(1).toLong()
            LongOp { it / number }
        }

        "->" in string -> {
            val [first, second] = string.split("->")
            LongOp { it.toString().replace(first, second).toLong() }
        }

        string == "bksp" -> LongOp { it.toString().dropLast(1).ifEmpty { "0" }.toLong() }

        string == "oct" -> LongOp { it.toString(8).toLong() }

        else -> LongOp { n -> "$n$string".toLong() }
    }
}

fun main() {
    val input = readInput("Day05")
    println("part1: ${Day05.part1(input)}")
    println("part1: ${Day05.part2(input)}")
}
