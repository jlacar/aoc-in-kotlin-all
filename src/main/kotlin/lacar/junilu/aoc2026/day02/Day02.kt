package lacar.junilu.aoc2026.day02

class Day02(val program: String) {

    fun distance(from: Char, to: Char): Int {
        val waypoints = "roygbvroygbv"
        return waypoints.drop(waypoints.indexOf(from) + 1).indexOf(to) + 1
    }

    fun traveled(): Int {
        return dist(program)
    }

    private fun dist(instructions: String): Int {
        var traveled = 0
        var current = 'r'
        for (next in instructions) {
            traveled += distance(current, next)
            current = next
        }
        return traveled
    }

    fun maxTraveled(): Int {
        val maximizedProgram = program
            .toCharArray()
            .sortedBy { distance('r', it) }
            .joinToString("")
            .reversed()

        return dist(maximizedProgram)
    }

}