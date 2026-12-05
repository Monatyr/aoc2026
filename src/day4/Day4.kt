package day4

import util.Problem

class Day4(private val lines: List<String>) : Problem<Int>() {
    override fun solveFirst(): Int {
        return lines.fold(0) { acc, next -> acc + solveBarcode(next) }
    }

    override fun solveSecond(): Int {
        return solveBarcode(lines.reduce { acc, next -> acc + next })
    }

    private fun solveBarcode(barcode: String): Int {
        for (patternSize in 1..barcode.length) {
            val pattern = barcode.substring(0, patternSize).toCharArray()
            var patternIndex = 0
            var found = true
            for (symbol in barcode) {
                if (symbol == pattern[patternIndex] || symbol == '?') {
                    patternIndex = (patternIndex + 1) % pattern.size
                } else if (pattern[patternIndex] == '?') {
                    pattern[patternIndex] = symbol
                    patternIndex = (patternIndex + 1) % pattern.size
                } else {
                    found = false
                    break
                }
            }
            if (found) return patternSize
        }
        return barcode.length
    }
}