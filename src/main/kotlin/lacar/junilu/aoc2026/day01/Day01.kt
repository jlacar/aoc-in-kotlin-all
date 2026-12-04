package lacar.junilu.aoc2026.day01

import lacar.junilu.common.findInts

/**
 * AoC 2026: Day 01 - Dusty Shed
 *
 * Puzzle page: http://adventofcode.com/2026/day/1
 */
class Day01(ids: List<Int>) {

    /**
     * IDs sorted by occurrence, the least common first, most common last.
     */
    private val idsSortedByOccurrences = ids.groupingBy { it }
        .eachCount()
        .toList()
        .sortedBy { it.second }
        .map { it.first }

    val threeLeastCommon: List<Int>
        get() = idsSortedByOccurrences.take(3)

    val threeMostCommon: List<Int>
        get() = idsSortedByOccurrences.takeLast(3)

    companion object {
        fun using(input: String) = Day01(input.findInts())
    }
}