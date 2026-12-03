import day1.Day1
import day2.Day2
import day3.Day3
import util.InputUtils

val DAY = 3

fun main() {
    val problem = Day3(InputUtils.getInput(DAY))
    val solution = problem.solve()
    println(solution.getResult())
}