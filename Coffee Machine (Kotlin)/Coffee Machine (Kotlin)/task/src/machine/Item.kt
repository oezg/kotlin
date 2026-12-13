package machine

sealed interface Item {
  fun display(amount: Int): String
}

enum class Supply(val description: String) : Item {
  WATER("ml of water"),
  MILK("ml of milk"),
  COFFEE_BEANS("grams of coffee beans") {
    override fun display(amount: Int) = "$amount g of coffee beans"
  },
  DISPOSABLE_CUPS("disposable cups");

  override fun display(amount: Int): String {
    return "$amount $description"
  }

  override fun toString() = name.replace('_', ' ').lowercase()
}

data object Money : Item {
  override fun display(amount: Int) = "$$amount of money"
}
