package day5

import util.Problem

enum class Operation {
    APPEND,
    MULTIPLY,
    DIVIDE,
    CHANGE,
}

class Day5(lines: List<String>) : Problem<Int>() {
    private val operations = HashMap<Operation, MutableList<Any>>()
    private val visited = HashSet<Int>()

    init {
        val input = lines[0].split(" ").map { it.removeSurrounding("[", "]") }
        for (el in input) {
            if (listOf("oct", "bksp").any { it in el }) {
                continue
            } else if ("->" in el) {
                operations.getOrPut(Operation.CHANGE) { mutableListOf() }
                    .add(Pair(el.split("->")[0], el.split("->")[1]))
            } else if ("*" in el) {
                operations.getOrPut(Operation.MULTIPLY) { mutableListOf() }.add(el[1].digitToInt())
            } else if ("/" in el) {
                operations.getOrPut(Operation.DIVIDE) { mutableListOf() }.add(el[1].digitToInt())
            } else {
                operations.getOrPut(Operation.APPEND) { mutableListOf() }.add(el.toInt())
            }
        }
    }

    override fun solveFirst(): Int {
        bfs()
        return visited.reduce { acc, i -> acc + i }
    }

    override fun solveSecond(): Int {
        visited.clear()
        bfs(true)
        return visited.reduce { acc, i -> acc + i }
    }

    private fun bfs(partTwo: Boolean = false) {
        val queue = mutableListOf(Pair(0, 0))
        visited.add(0)
        while (queue.isNotEmpty()) {
            val (currEl, currDepth) = queue.removeAt(0)
            for (digit in operations[Operation.APPEND]!!) {
                val newVal = currEl * 10 + digit as Int
                if (newVal !in visited && ((partTwo && newVal < 10000) || currDepth < 3)) {
                    queue.add(Pair(newVal, currDepth + 1))
                    visited.add(newVal)
                }
            }
            for (change in operations[Operation.CHANGE]!!) {
                when (change) {
                    is Pair<*, *> -> {
                        val newVal = currEl.toString().replace(change.first as String, change.second as String).toInt()
                        if (newVal !in visited && ((partTwo && newVal < 10000) || currDepth < 3)) {
                            queue.add(Pair(newVal, currDepth + 1))
                            visited.add(newVal)
                        }
                    }
                }
            }
            for (multiplier in operations[Operation.MULTIPLY]!!) {
                val newVal = currEl * multiplier as Int
                if (newVal !in visited && ((partTwo && newVal < 10000) || currDepth < 3)) {
                    queue.add(Pair(newVal, currDepth + 1))
                    visited.add(newVal)
                }
            }
            for (divider in operations[Operation.DIVIDE]!!) {
                val newVal = currEl / divider as Int
                if (newVal !in visited && ((partTwo && newVal < 10000) || currDepth < 3)) {
                    queue.add(Pair(newVal, currDepth + 1))
                    visited.add(newVal)
                }
            }
            val bkspVal = currEl / 10
            if (bkspVal !in visited && ((partTwo && bkspVal < 10000) || currDepth < 3)) {
                queue.add(Pair(bkspVal , currDepth + 1))
                visited.add(bkspVal)
            }
            val octVal = toOct(currEl)
            if (octVal !in visited && ((partTwo && octVal < 10000) || currDepth < 3)) {
                queue.add(Pair(octVal, currDepth + 1))
                visited.add(octVal)
            }
        }
    }

    private fun toOct(value: Int): Int {
        if (value == 0) return 0
        var current = value
        var place = 1
        var result = 0
        while (current > 0) {
            val digit = current % 8
            result += digit * place
            place *= 10
            current /= 8
        }
        return result
    }
}
