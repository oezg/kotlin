package converter

fun main() {
  print("Enter a number and a measure of length: ")
  val (n, unit) = readln().split(' ', limit = 2)
  val measure = Measure.fromString(unit)
  val output = measure?.let { formatConversion(n.toDouble(), it) }
  println(output ?: "Wrong input. Unknown unit $unit")
}

private fun formatConversion(amount: Double, measure: Measure): String {
  val meters = measure.toMeters(amount)
  return "$amount ${measure.displayName(amount)} is $meters ${Measure.METER.displayName(meters)}"
}
