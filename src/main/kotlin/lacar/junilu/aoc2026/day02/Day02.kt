package lacar.junilu.aoc2026.day02

class Day02(val program: String) {

    fun traveled() = totalDistance(program)

    fun maxTraveled() = totalDistance(
        program
            .toCharArray()
            .sortedBy { distance('r', it) }
            .joinToString("")
            .reversed())

    private fun distance(start: Char, end: Char): Int {
        val waypoints = "roygbvroygbv"
        return waypoints.drop(waypoints.indexOf(start) + 1).indexOf(end) + 1
    }

    private fun totalDistance(instructions: String): Int {
        return ("r$instructions").windowed(size = 2).sumOf { distance(it[0], it[1]) }
    }

}