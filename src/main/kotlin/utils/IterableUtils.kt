package com.shykial.utils

fun <T> Iterable<T>.groupByCount(): Map<T, Int> = groupingBy { it }.eachCount()

fun String.groupByCount(): Map<Char, Int> = groupingBy { it }.eachCount()
