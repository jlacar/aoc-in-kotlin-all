package lacar.junilu.aoc2026.day01

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import lacar.junilu.product
import lacar.junilu.readPuzzleText

class Day01FunSpec : FunSpec({
    context("Solutions") {
        val gitHubInput = Day01.using(readPuzzleText("aoc2026/day01-gh"))

        test("Part 1 solution") {
            gitHubInput.threeMostCommon().product() shouldBe 485695285
        }

        test("Part 2 solution") {
            gitHubInput.threeLeastCommon().product() shouldBe 104035328
        }
    }

    context("Examples") {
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

        test("Part 1 example") {
            sampleInput.threeMostCommon().product() shouldBe 186276
        }

        test("Part 2 example") {
            sampleInput.threeLeastCommon().product() shouldBe 193050
        }
    }

})
