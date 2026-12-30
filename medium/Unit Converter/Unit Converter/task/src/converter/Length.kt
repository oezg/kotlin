package converter

enum class Length(
  override val factor: Double,
  override val singular: String,
  override val plural: String,
  override val abbreviation: String,
) : Measure {
  METER(1.0, "meter", "meters", "m"),
  KILOMETER(1000.0, "kilometer", "kilometers", "km"),
  CENTIMETER(0.01, "centimeter", "centimeters", "cm"),
  MILLIMETER(0.001, "millimeter", "millimeters", "mm"),
  MILE(1609.35, "mile", "miles", "mi"),
  YARD(0.9144, "yard", "yards", "yd"),
  FOOT(0.3048, "foot", "feet", "ft"),
  INCH(0.0254, "inch", "inches", "in"),
}
