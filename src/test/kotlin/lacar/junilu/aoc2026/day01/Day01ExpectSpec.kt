package lacar.junilu.aoc2026.day01

import io.kotest.core.spec.style.ExpectSpec
import io.kotest.matchers.shouldBe
import lacar.junilu.product
import lacar.junilu.readPuzzleText

class Day01ExpectSpec : ExpectSpec({
    context("Day 1 solutions") {
        val gitHubInput = Day01.using(readPuzzleText("aoc2026/day01-gh"))
        expect("Part 1 is correct") {
            gitHubInput.threeMostCommon().product() shouldBe 485695285
        }
        expect("Part 2 is correct") {
            gitHubInput.threeLeastCommon().product() shouldBe 104035328
        }
    }

    context("Day 1 examples") {
        val sampleInput = Day01.using("""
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

        expect("Part 1 matches example") {
            sampleInput.threeMostCommon().product() shouldBe 186276
        }

        expect("Part 2 matches example") {
            sampleInput.threeLeastCommon().product() shouldBe 193050
        }
    }
})
