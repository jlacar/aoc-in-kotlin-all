package lacar.junilu.aoc2026.day03

import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withData
import io.kotest.matchers.shouldBe
import lacar.junilu.readPuzzleLines

class Day03FunSpec : FunSpec({
    context("Part 1 examples") {
        context("Grids with 1 square") {
            val grids = listOf(
                """
                #...#
                .....
                .....
                .....
                #...#
                """,

                """
                .#..#
                .....
                .....
                .#..#
                .....
                """,

                """
                .....
                .....
                .##..
                .##..
                .....
                """,

                """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#                            
                """
            ).map { it.trimIndent() }

            withData(grids) { grid ->
                Day03(grid.lines()).squareCount() shouldBe 1
            }
        }

        context("Grids with 2 squares") {
            val grids = listOf(
                """
                #..#
                .##.
                .##.
                #..#
                """,

                """
                #...#
                .....
                ..#.#
                .....
                #.#.#
                """,

                """
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
                """,

                """
                .##..
                .##.#
                .....
                #.##.
                ..##.
                """
            ).map { it.trimIndent() }

            withData(grids) { grid ->
                Day03(grid.lines()).squareCount() shouldBe 2
            }
        }

        context("Grid with 5 squares") {
            val grids = listOf(
                """
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
                """.trimIndent()
            )

            withData(grids) { grid ->
                Day03(grid.lines()).squareCount() shouldBe 5
            }
        }

        context("Grid with 30 squares") {
            val grids = listOf(
                """
                #####
                #####
                #####
                #####
                #####
                """.trimIndent()
            )

            withData(grids) { grid ->
                Day03(grid.lines()).squareCount() shouldBe 30
            }
        }
    }

    context("Solutions") {
        val grid = readPuzzleLines("aoc2026/day03-gh")

        test("Part 1 solution") {
            Day03(grid).squareCount() shouldBe -1
        }

        xtest("Part 2 solution") {
            Day03(grid).squareCount() shouldBe -1
        }
    }
})
