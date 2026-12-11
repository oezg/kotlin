package first_project

val earnings = listOf(
  "Bubblegum" to 202,
  "Toffee" to 118,
  "Ice cream" to 2250,
  "Milk chocolate" to 1680,
  "Doughnut" to 1075,
  "Pancake" to 80,
)

fun main() {
  println("Earned amount:")
  earnings.forEach { println("${it.first}: $${it.second}") }
  println()
  val income = earnings.sumOf { it.second }
  println("Income: $$income")
  println("Staff expenses:")
  val staff = readln().toInt()
  println("Other expenses:")
  val other = readln().toInt()
  val net = income - staff - other
  println("Net income: $$net")

}
