package lacar.junilu.aoc2026.day02

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import lacar.junilu.readPuzzleText

class Day02FunSpec : FunSpec({
    val gitHubInput = Day02(readPuzzleText("aoc2026/day02-gh"))

    context("Solutions") {
        test("Part 1") {
            gitHubInput.traveled() shouldBe 3225
        }

        test("Part 2") {
            gitHubInput.maxTraveled() shouldBe 5455
        }
    }

    context("Examples") {
        test("Part 1 Samples") {
            Day02("obbvb").traveled() shouldBe 16
            Day02("roygbv").traveled() shouldBe 11
            Day02("vbgyor").traveled() shouldBe 30
            Day02("vvvvvv").traveled() shouldBe 35
        }

        test("Part 2 Samples") {
            Day02("rybryb").maxTraveled() shouldBe 32
            Day02("vrvbvg").maxTraveled() shouldBe 33
            Day02("groovyyoyo").maxTraveled() shouldBe 55
            Day02("roygbvroygbvroygbv").maxTraveled() shouldBe 103
        }
    }
})
