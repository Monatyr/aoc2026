package day1

import util.Problem
import util.Solution

class Day1(lines: List<String>) : Problem<Int>() {
    private val counts = mutableMapOf<Int, Int>()

    init {
        for (line in lines) {
            val id = line.trim().toInt()
            counts[id] = counts.getOrDefault(id, 0) + 1
        }
    }

    override fun solve() : Solution<Int> {
        val res1 = solveVariant(true)
        val res2 = solveVariant(false)
        return object : Solution<Int> {
            override fun getResult() = Pair(res1, res2)
        }
    }

    private fun solveVariant(top: Boolean): Int {
        val candidates = ArrayList<Pair<Int, Int>>()
        val iterator = counts.iterator()
        while (iterator.hasNext()) {
            val (key, value) = iterator.next()
            if (candidates.size < 3) {
                candidates.add(Pair(key, value))
                continue
            }
            val indexToReplace = if (top) candidates.indexOf(candidates.minBy { it.second }) else candidates.indexOf(candidates.maxBy { it.second })
            if ( (top && value > candidates[indexToReplace].second) || (!top && value < candidates[indexToReplace].second)) {
                candidates[indexToReplace] = Pair(key, value)
            }
        }
        return candidates.fold(1) { acc, pair -> acc * pair.first }
    }
}