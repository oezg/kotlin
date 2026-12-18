fun main() {
  val n = readln().toInt()
  val incomes = List(n) { readln().toInt() }
  val percents = List(n) { readln().toInt() / 100.0 }
  val taxes = incomes.zip(percents).map { it.first * it.second }
  val most = taxes.indexOf(taxes.max()) + 1
  println(most)
}
