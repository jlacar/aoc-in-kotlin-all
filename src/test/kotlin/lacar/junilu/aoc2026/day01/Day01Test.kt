package lacar.junilu.aoc2026.day01

import lacar.junilu.common.findInts
import lacar.junilu.product
import lacar.junilu.readPuzzleText
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Day01Test {

    val gitHubInput = Day01.using(readPuzzleText("aoc2026/day01-gh"))

    @Test
    fun `Part 1 solution`() {
        assertEquals(485695285, gitHubInput.threeMostCommon().product())
    }

    @Test
    fun `Part 2 solution`() {
        assertEquals(104035328, gitHubInput.threeLeastCommon().product())
    }

    private val sampleInput = Day01.using("""
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76""")

    @Test
    fun part1Sample() {
        assertEquals(186276, sampleInput.threeMostCommon().product())
    }

    @Test
    fun part2Sample() {
        assertEquals(193050, sampleInput.threeLeastCommon().product())
    }
}
