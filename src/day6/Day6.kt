package day6

import util.Problem
import kotlin.math.max
import kotlin.math.sqrt

class Day6(lines: List<String>) : Problem<Int>() {
    private val graph = HashMap<Int, MutableSet<Int>>().withDefault { mutableSetOf() }
    private val maxDistance: Int
    private val id1 = Pair(47, 30)
    private val id2 = Pair(29, 59)
    private val id3 = Pair(56, 35)

    init {
        for (line in lines) {
            val parts = line.trim().split("-")
            val node = parts[0].toInt()
            val neighbors = parts[1].split(",").map(String::toInt)
            for (neighbor in neighbors) {
                graph[node] = graph.getValue(node)
                graph[node]?.add(neighbor)
                graph[neighbor] = graph.getValue(neighbor)
                graph[neighbor]?.add(node)
            }
        }
        maxDistance = sqrt(graph.keys.size.toDouble()).toInt() - 1
    }

    override fun solveFirst(): Int {
        for (node in graph.keys) {
            if (bfs(node)) return node
        }
        return -1
    }

    override fun solveSecond(): Int {
        val problemId = 2026
        var res = 0
        return res
    }

    private fun bfs(source: Int) : Boolean {
        val visited = mutableSetOf(source)
        val queue = ArrayDeque(elements = listOf(Pair(source, 0)))
        var localMaxDistance = 0

        while (queue.isNotEmpty()) {
            val (currNode, distance) = queue.removeFirst()
            if (distance > maxDistance) return false
            localMaxDistance = max(localMaxDistance, distance)
            for (neighbor in graph[currNode]!!) {
               if (neighbor in visited) continue
                visited.add(neighbor)
                queue.add(Pair(neighbor, distance + 1))
            }
        }
        return localMaxDistance == maxDistance
    }
}