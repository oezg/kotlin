package machine

sealed interface Item

enum class Supply : Item {
  WATER,
  MILK,
  COFFEE_BEANS,
  DISPOSABLE_CUPS
}

data object Money : Item

typealias Reserve = Map<Item, Int>