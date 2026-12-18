fun main() {
  val numbers = readNumbers(readNumber())
  val result = numbers.indexOf(numbers.max())
  println(result)
}

fun readNumber() = readln().toInt()

fun readNumbers(n: Int) = List(n) { readNumber() }
