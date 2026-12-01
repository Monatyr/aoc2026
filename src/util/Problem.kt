package util

abstract class Problem<T>() {
    abstract fun solve(): Solution<T>
}