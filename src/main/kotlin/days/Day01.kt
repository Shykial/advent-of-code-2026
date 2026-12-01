package com.shykial.days

import com.shykial.utils.groupByCount
import com.shykial.utils.readInputLines

object Day01 {
    fun part1(input: List<String>): Long = input.map { it.toLong() }.findProductOfTop3Values()

    fun part2(input: List<String>): Long = input.map { it.toLong() }.findProductOfTop3Values(inverseSort = true)

    private fun List<Long>.findProductOfTop3Values(inverseSort: Boolean = false) =
        groupByCount()
            .entries.sortedBy { if (inverseSort) it.value else -it.value }
            .take(3)
            .fold(1L) { acc, entry -> acc * entry.key }
}

fun main() {
    val input = readInputLines("Day01")
    println("part1: ${Day01.part1(input)}")
    println("part2: ${Day01.part2(input)}")
}
