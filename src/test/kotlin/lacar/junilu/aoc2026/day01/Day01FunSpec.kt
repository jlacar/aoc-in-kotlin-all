package lacar.junilu.aoc2026.day01

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import lacar.junilu.product
import lacar.junilu.readPuzzleText


class Day01FunSpec : FunSpec({
    val gitHubInput = Day01.using(readPuzzleText("aoc2026/day01-gh"))

    test("Part 1 solution") {
        gitHubInput.threeMostCommon().product() shouldBe 485695285
    }

    test("Part 2 solution") {
        gitHubInput.threeLeastCommon().product() shouldBe 104035328
    }
})
