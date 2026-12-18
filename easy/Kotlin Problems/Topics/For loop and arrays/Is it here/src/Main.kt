fun main() {
  val numbers = readNumbers(readNumber())
  val seek = readNumber()
  val result = if (numbers.contains(seek)) "YES" else "NO"
  println(result)
}

fun readNumber() = readln().toInt()

fun readNumbers(n: Int) = List(n) { readNumber() }
