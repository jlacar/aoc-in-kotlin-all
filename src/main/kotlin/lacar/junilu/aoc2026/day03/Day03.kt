package lacar.junilu.aoc2026.day03

class Day03(val grid: List<String>) {

    val width = grid.first().length

    fun gridAlignedSquares(): Int = (2..width).sumOf { squaresWith(it) }

    private fun squaresWith(size: Int): Int {
        return grid.windowed(size, 1).sumOf {
            cornersFrom(it.first(), it.last(), size)
        }
    }

    private fun cornersFrom(top: String, bottom: String, size: Int): Int {
        val topCorners = top.windowed(size, 1).map { "${it.first()}${it.last()}" }
        val bottomCorners = bottom.windowed(size, 1).map { "${it.first()}${it.last()}" }

        return topCorners.mapIndexed { index, corners ->
            if (corners == "##" && bottomCorners[index] == "##") 1 else 0
        }.sum()
    }
}