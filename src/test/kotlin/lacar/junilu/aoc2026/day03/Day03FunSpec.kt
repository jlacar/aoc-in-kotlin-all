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
                Day03(grid.lines()).gridAlignedSquares() shouldBe 1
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
                Day03(grid.lines()).gridAlignedSquares() shouldBe 2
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
                Day03(grid.lines()).gridAlignedSquares() shouldBe 5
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
                Day03(grid.lines()).gridAlignedSquares() shouldBe 30
            }
        }
    }

    context("Solutions") {
        val grid = readPuzzleLines("aoc2026/day03-gh")

        test("Part 1 solution") {
            Day03(grid).gridAlignedSquares() shouldBe 400
        }

        xtest("Part 2 solution") {
            Day03(grid).gridAlignedSquares() shouldBe -1
        }
    }
})
