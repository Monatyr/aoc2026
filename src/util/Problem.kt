package util

abstract class Problem<T>() {
    protected abstract fun solveFirst(): T

    protected abstract fun solveSecond(): T

    fun solve(): Solution<T> {
        val res1 = solveFirst()
        val res2 = solveSecond()
        return object : Solution<T> {
            override fun getResult() = Pair(res1, res2)
        }
    }
}