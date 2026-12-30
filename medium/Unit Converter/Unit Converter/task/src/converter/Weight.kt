package converter

enum class Weight(
  override val factor: Double,
  override val singular: String,
  override val plural: String,
  override val abbreviation: String,
) : Measure {
  GRAM(1.0, "gram", "grams", "g"),
  KILOGRAM(1000.0, "kilogram", "kilograms", "kg"),
  MILLIGRAM(0.001, "milligram", "milligrams", "mg"),
  POUND(453.592, "pound", "pounds", "lb"),
  OUNCE(28.3495, "ounce", "ounces", "oz"),
}
