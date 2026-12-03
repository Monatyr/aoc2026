package day3

import util.Problem
import kotlin.math.min

class Day3(private val grid: List<String>) : Problem<Int>() {
    private val height = grid.size
    private val width = grid[0].length

    override fun solveFirst(): Int {
        var res = 0
        for (i in 0..<height - 1) {
            for (j in 0..<width - 1) {
                if (grid[i][j] != '#') continue
                val sideLengthMax = min(height - i - 1, width - j - 1)
                for (sideLength in 1..sideLengthMax) {
                    if (grid[i + sideLength][j] != '#') continue
                    if (grid[i + sideLength][j + sideLength] != '#') continue
                    if (grid[i][j + sideLength] != '#') continue
                    res++
                }
            }
        }
        return res
    }

    override fun solveSecond(): Int {
        var res = 0
        // For each upper "left" point of the square
        for (i in 0..<height - 1) {
            for (j in 0..<width - 1) {
                if (grid[i][j] != '#') continue
                // Find first height-wise point to the right
                for (k in i..<height) {
                    for (l in j + 1..<width) {
                        val heightDiff = k - i
                        val widthDiff = l - j
                        if (grid[k][l] != '#') continue
                        if (i + widthDiff >= height || j - heightDiff < 0) continue
                        if (k + widthDiff >= height || l - heightDiff < 0) continue
                        if (grid[i + widthDiff][j - heightDiff] != '#') continue
                        if (grid[k + widthDiff][l - heightDiff] != '#') continue
                        res++
                    }
                }
            }
        }
        return res
    }
}