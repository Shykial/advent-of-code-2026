package com.shykial.utils

fun <T> Iterable<T>.groupByCount(): Map<T, Int> = groupingBy { it }.eachCount()
