import day1.Day1
import util.InputUtils

val DAY = 1

fun main() {
    val problem = Day1(InputUtils.getInput(DAY))
    val solution = problem.solve()
    println(solution.getResult())
}