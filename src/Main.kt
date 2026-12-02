import day1.Day1
import day2.Day2
import util.InputUtils

val DAY = 2

fun main() {
    val problem = Day2(InputUtils.getInput(DAY))
    val solution = problem.solve()
    println(solution.getResult())
}