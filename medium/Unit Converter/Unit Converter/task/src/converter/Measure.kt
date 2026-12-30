package converter

sealed interface Measure {
  val factor: Double
  val singular: String
  val plural: String
  val abbreviation: String

  fun matches(input: String) = input == abbreviation || input == singular || input == plural

  private fun display(amount: Double) = "$amount ${if (amount == 1.0) singular else plural}"

  companion object {

    private fun fromString(input: String): Measure? {
      val normalized = input.trim().lowercase()
      return Length.entries.find { it.matches(normalized) }
        ?: Weight.entries.find { it.matches(normalized) }
    }

    fun convert(amount: Double, source: String, target: String): ConversionResult {
      val a = fromString(source)
      val b = fromString(target)
      val compatible = a is Length && b is Length || a is Weight && b is Weight
      return if (compatible) {
        val converted = amount * a.factor / b.factor
        ConversionResult.Success(a.display(amount), b.display(converted))
      } else {
        ConversionResult.Failure(a?.plural, b?.plural)
      }
    }
  }
}
