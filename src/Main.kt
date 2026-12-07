import day1.Day1
import day2.Day2
import day3.Day3
import day4.Day4
import day5.Day5
import day6.Day6
import util.InputUtils

val DAY = 6

fun main() {
    val problem = Day6(InputUtils.getInput(DAY))
    val solution = problem.solve()
    println(solution.getResult())
}