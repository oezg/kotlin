package machine

sealed interface SellResult

data object Sold : SellResult

data class Missing(val supply: Supply) : SellResult
