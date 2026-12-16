package machine

enum class CoffeeType(val water: Int, val milk: Int, val coffeeBeans: Int, val cost: Int) {
  ESPRESSO(water = 250, milk = 0, coffeeBeans = 16, cost = 4),
  LATTE(water = 350, milk = 75, coffeeBeans = 20, cost = 7),
  CAPPUCCINO(water = 200, milk = 100, coffeeBeans = 12, cost = 6),
}

sealed interface CoffeeOption {
  data object Back : CoffeeOption

  data class Type(val coffeeType: CoffeeType) : CoffeeOption
}
