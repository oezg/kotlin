package converter

sealed interface Measure {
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
        ?: Temperature.entries.find { it.matches(normalized) }
    }

    fun convert(amount: Double, source: String, target: String): ConversionResult {
      val a = fromString(source)
      val b = fromString(target)
      val converted = when(a) {
        is Length if b is Length -> {
            if (amount < 0) return ConversionResult.InvalidAmount("Length")
            amount * a.factor / b.factor
          }
          is Weight if b is Weight -> {
            if (amount < 0) return ConversionResult.InvalidAmount("Weight")
            amount * a.factor / b.factor
          }
          is Temperature if b is Temperature -> b.fromKelvin(a.toKelvin(amount))
          else -> return ConversionResult.Incompatible(a?.plural, b?.plural)
        }
      return ConversionResult.Success(a.display(amount), b.display(converted))
    }
  }
}
