package lacar.junilu.aoc2026.day01

import lacar.junilu.common.findInts

/**
 * AoC 2026: Day 01 - Dusty Shed
 *
 * Puzzle page: http://adventofcode.com/2026/day/1
 */
class Day01(val ids: List<Int>) {
    fun threeLeastCommon(): List<Int> = idsSortedByOccurrences().take(3)

    fun threeMostCommon(): List<Int> = idsSortedByOccurrences().takeLast(3)

    private fun idsSortedByOccurrences() = ids.groupingBy { it }
        .eachCount()
        .toList()
        .sortedBy { it.second }
        .map { it.first }

    companion object {
        fun using(input: String) = Day01(input.findInts())
    }
}