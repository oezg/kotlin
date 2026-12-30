package converter

enum class Temperature(
  override val singular: String,
  override val plural: String,
  override val abbreviation: String,
) : Measure {
  CELSIUS("degree Celsius", "degrees Celsius", "c") {
    override fun matches(input: String) =
      input in listOf("degree celsius", "degrees celsius", "celsius", "dc", "c")

    override fun fromKelvin(amount: Double) = amount - 273.15

    override fun toKelvin(amount: Double) = amount + 273.15
  },
  FAHRENHEIT("degree Fahrenheit", "degrees Fahrenheit", "f") {
    override fun matches(input: String) =
      input in listOf("degree fahrenheit", "degrees fahrenheit", "fahrenheit", "df", "f")

    override fun fromKelvin(amount: Double) = amount * 9 / 5 - 459.67

    override fun toKelvin(amount: Double) = (amount + 459.67) * 5 / 9
  },
  KELVIN("kelvin", "kelvins", "k");

  open fun toKelvin(amount: Double): Double = amount

  open fun fromKelvin(amount: Double): Double = amount
}
