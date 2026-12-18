fun main() {
  val numbers = readNumbers(readNumber())
  val result = countTriples(numbers)
  println(result)
}

fun countTriples(numbers: List<Int>): Int {
  val n2 = numbers.drop(1)
  val n3 = n2.drop(1)
  val result = n3.indices.count { index ->
    (numbers[index] == n2[index] - 1) && (n2[index] == n3[index] - 1)
  }
  return result
}

fun readNumber() = readln().toInt()

fun readNumbers(n: Int) = List(n) { readNumber() }
