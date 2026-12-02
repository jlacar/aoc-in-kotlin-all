package lacar.junilu.aoc2026.day02

import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.shouldBe
import lacar.junilu.readPuzzleText

class Day02FunSpec : FunSpec({
    context("Solutions") {
        val gitHubInput = Day02(readPuzzleText("aoc2026/day02-gh"))

        test("Part 1") {
            gitHubInput.traveled() shouldBe 3225
        }

        test("Part 2") {
            gitHubInput.maxTraveled() shouldBe 5455
        }
    }

    context("Part 1 Examples") {
        withTests(
            ("obbvb" to 16),
            ("roygbv" to 11),
            ("vbgyor" to 30),
            ("vvvvvv" to 35)
        ) { (program, expectedDistance) ->
            Day02(program).traveled() shouldBe expectedDistance
        }
    }

    context("Part 2 Examples") {
        withTests(
            ("rybryb" to 32),
            ("vrvbvg" to 33),
            ("groovyyoyo" to 55),
            ("roygbvroygbvroygbv" to 103)
        )
        { (program, expectedDistance) ->
            Day02(program).maxTraveled() shouldBe expectedDistance
        }
    }
})
