package converter

fun main() {
  run()
}

private tailrec fun run() {
  print("Enter what you want to convert (or exit): ")
  val input = readln()
  if (input == "exit") return
  val (n, source, _, target) = input.split(' ', limit = 4)
  val output =
    when (val result = Measure.convert(n.toDouble(), source, target)) {
      is ConversionResult.Success -> "${result.input} is ${result.outcome}"
      is ConversionResult.Incompatible ->
        "Conversion from ${result.source ?: "???"} to ${result.target ?: "???"} is impossible"
      is ConversionResult.InvalidAmount -> "${result.measure} shouldn't be negative"
    }
  println(output)
  println()
  run()
}
