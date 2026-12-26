package cinema

sealed interface SellResult {
  data object InvalidPosition: SellResult
  data object AlreadySold: SellResult
  data class Success(val price: Int): SellResult
}
