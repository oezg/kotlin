package machine

class CoffeeMachine(
  private var water: Int,
  private var milk: Int,
  private var coffeeBeans: Int,
  private var disposableCups: Int,
  private var money: Int,
) {

  init {
    require(reserves.values.all { it >= 0 })
  }

  val reserves: Reserve
    get() = (Supply.entries + Money).associateWith { get(it) }

  fun fill(supply: Supply, amount: Int) {
    require(amount >= 0)

    when (supply) {
      Supply.WATER -> water += amount
      Supply.MILK -> milk += amount
      Supply.COFFEE_BEANS -> coffeeBeans += amount
      Supply.DISPOSABLE_CUPS -> disposableCups += amount
    }
  }

  operator fun get(item: Item): Int =
    when (item) {
      Supply.WATER -> water
      Supply.MILK -> milk
      Supply.COFFEE_BEANS -> coffeeBeans
      Supply.DISPOSABLE_CUPS -> disposableCups
      Money -> money
    }

  private fun canSell(coffee: Coffee): SellResult {
    return when {
      water < coffee.water -> Missing(Supply.WATER)
      milk < coffee.milk -> Missing(Supply.MILK)
      coffeeBeans < coffee.coffeeBeans -> Missing(Supply.COFFEE_BEANS)
      disposableCups == 0 -> Missing(Supply.DISPOSABLE_CUPS)
      else -> Sold
    }
  }

  fun sell(coffee: Coffee): SellResult {
    val result = canSell(coffee)
    if (result is Missing) return result

    water -= coffee.water
    milk -= coffee.milk
    coffeeBeans -= coffee.coffeeBeans
    disposableCups--
    money += coffee.cost

    return result
  }

  fun take(): Int {
    val temp = money
    money = 0
    return temp
  }
}
