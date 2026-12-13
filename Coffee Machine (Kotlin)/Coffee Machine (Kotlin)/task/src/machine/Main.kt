package machine

fun main() {
  val machine =
    CoffeeMachine(water = 400, milk = 540, coffeeBeans = 120, disposableCups = 9, money = 550)
  loop(machine)
}

tailrec fun loop(machine: CoffeeMachine) {
  println("Write action (${Action.entries.joinToString { it.name.lowercase() }}):")
  val action = Action.valueOf(readln().uppercase())
  println()
  when (action) {
    Action.BUY -> {
      println(
        "What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:",
      )
      val choice = CoffeeType.of(readln())
      if (choice != null) {
        when (val supplyCheck = machine.sell(choice)) {
          Sold -> println("I have enough resources, making you a coffee!")
          is Missing -> println("Sorry, not enough ${supplyCheck.supply}!")
        }
      }
    }
    Action.FILL -> {
      Supply.entries.forEach {
        println("Write how many ${it.description} you want to add:")
        machine.fill(it, readln().toInt())
      }
    }
    Action.TAKE -> println("I gave you $${machine.take()}")
    Action.REMAINING -> {
      println("The coffee machine has:")
      println(machine)
    }
    Action.EXIT -> return
  }
  println()
  loop(machine)
}