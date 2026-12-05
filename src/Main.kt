import day1.Day1
import day2.Day2
import day3.Day3
import day4.Day4
import util.InputUtils

val DAY = 4

fun main() {
    val problem = Day4(InputUtils.getInput(DAY))
    val solution = problem.solve()
    println(solution.getResult())
}