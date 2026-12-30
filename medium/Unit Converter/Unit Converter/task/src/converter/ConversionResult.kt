package converter

sealed interface ConversionResult {
  data class Success(val input: String, val outcome: String) : ConversionResult

  data class Incompatible(val source: String?, val target: String?) : ConversionResult

  data class InvalidAmount(val measure: String) : ConversionResult
}
