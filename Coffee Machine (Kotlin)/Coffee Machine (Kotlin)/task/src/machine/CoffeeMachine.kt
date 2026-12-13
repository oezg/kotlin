package machine

class CoffeeMachine(
  private var water: Int,
  private var milk: Int,
  private var coffeeBeans: Int,
  private var disposableCups: Int,
  private var money: Int,
) {

  operator fun get(item: Item): Int =
    when (item) {
      Supply.WATER -> water
      Supply.MILK -> milk
      Supply.COFFEE_BEANS -> coffeeBeans
      Supply.DISPOSABLE_CUPS -> disposableCups
      Money -> money
    }

  private fun canSell(coffeeType: CoffeeType): SellResult {
    return when {
      water < coffeeType.water -> Missing(Supply.WATER)
      milk < coffeeType.milk -> Missing(Supply.MILK)
      coffeeBeans < coffeeType.coffeeBeans -> Missing(Supply.COFFEE_BEANS)
      disposableCups == 0 -> Missing(Supply.DISPOSABLE_CUPS)
      else -> Sold
    }
  }

  fun sell(coffeeType: CoffeeType): SellResult {
    val result = canSell(coffeeType)
    if (result is Missing) return result

    water -= coffeeType.water
    milk -= coffeeType.milk
    coffeeBeans -= coffeeType.coffeeBeans
    disposableCups--
    money += coffeeType.cost

    return result
  }

  fun fill(supply: Supply, amount: Int) {
    require(amount >= 0)

    when (supply) {
      Supply.WATER -> water += amount
      Supply.MILK -> milk += amount
      Supply.COFFEE_BEANS -> coffeeBeans += amount
      Supply.DISPOSABLE_CUPS -> disposableCups += amount
    }
  }

  fun take(): Int {
    val temp = money
    money = 0
    return temp
  }

  override fun toString(): String {
    return (Supply.entries + Money).joinToString("\n") { it.display(get(it)) }
  }
}
