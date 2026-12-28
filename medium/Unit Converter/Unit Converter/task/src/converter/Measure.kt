package converter

enum class Measure(
  private val metersPerUnit: Double,
  private val singular: String,
  private val plural: String,
  private val abbrev: String,
) {
  METER(1.0, "meter", "meters", "m"),
  KILOMETER(1000.0, "kilometer", "kilometers", "km"),
  CENTIMETER(0.01, "centimeter", "centimeters", "cm"),
  MILLIMETER(0.001, "millimeter", "millimeters", "mm"),
  MILE(1609.35, "mile", "miles", "mi"),
  YARD(0.9144, "yard", "yards", "yd"),
  FOOT(0.3048, "foot", "feet", "ft"),
  INCH(0.0254, "inch", "inches", "in");

  fun toMeters(amount: Double) = amount * metersPerUnit

  private fun matches(input: String) = input == abbrev || input == singular || input == plural

  fun displayName(amount: Double) = if (amount == 1.0) singular else plural

  companion object {

    fun fromString(input: String): Measure? {
      val normalized = input.trim().lowercase()
      return entries.firstOrNull { it.matches(normalized) }
    }
  }
}
