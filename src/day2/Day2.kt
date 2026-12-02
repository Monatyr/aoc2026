package day2

import util.Problem

class Day2(lines: List<String>) : Problem<Int>() {
    private val colors = listOf('r', 'o', 'y', 'g', 'b', 'v')
    private val distances = mutableMapOf<Char, MutableMap<Char, Int>>()
    private val existingColors = HashSet<Char>()
    private val instructions = lines[0]

    init {
        for ((index, color) in colors.withIndex()) {
            distances[color] = mutableMapOf()
            for (k in 1..colors.size) {
                distances[color]?.set(colors[(index + k) % colors.size], k)
            }
        }
    }

    private fun getDistance(source: Char, target: Char) =
        distances.getOrDefault(source, mutableMapOf()).getOrDefault(target, 0)

    override fun solveFirst(): Int {
        var res = 0
        var pos = 'r'
        for (instr in instructions) {
            res += getDistance(pos, instr)
            pos = instr
        }
        return res
    }

    override fun solveSecond(): Int {
        val colorCounts = mutableMapOf('r' to 1)
        for (instr in instructions) {
            existingColors.add(instr)
            colorCounts[instr] = colorCounts.getOrDefault(instr, 0) + 1
        }
        var res = 0
        for (occurrences in colorCounts.values) {
            res += (occurrences - 1) * 6
        }
        var pos = 'r'
        repeat(colorCounts.size - 1) {
            val charIndex = colors.indexOf(pos)
            for (i in 1..<colors.size) {
                val index = (charIndex - i + colors.size) % colors.size
                if (colors[index] in existingColors) {
                    res += getDistance(pos, colors[index])
                    pos = colors[index]
                    break
                }
            }
        }
        return res
    }
}