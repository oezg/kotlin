package machine

class ConsoleUI(private val controller: MachineController) {

  private val actionPrompt =
    "Write action (${Action.entries.joinToString { it.name.lowercase() }}):"
  private val buyPrompt =
    "What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:"

  tailrec fun run(current: Prompt?) {
    if (current == null) return
    println(prompt(current))
    val response = controller.handle(readln())
    println()
    response.result?.let { println(display(it)) }
    run(response.nextPrompt)
  }

  private fun prompt(current: Prompt): String =
    when (val prompt = current) {
      Prompt.Action -> actionPrompt
      Prompt.Buy -> buyPrompt
      is Prompt.Fill -> fillPrompt(prompt.supply)
    }

  private fun display(result: ActionResult): String =
    when (result) {
      is ActionResult.GaveMoney -> "I gave you $${result.amount}"
      is ActionResult.SoldCoffee ->
        when (result.sellResult) {
          Sold -> "I have enough resources, making you a coffee!"
          is Missing ->
            "Sorry, not enough ${result.sellResult.supply.name.lowercase().replace('_', ' ')}!"
        }
      is ActionResult.InvalidInput -> result.message
      is ActionResult.Display ->
        buildString {
          appendLine("The coffee machine has:")
          appendLine("${result.reserves[Supply.WATER]} ml of water")
          appendLine("${result.reserves[Supply.MILK]} ml of milk")
          appendLine("${result.reserves[Supply.COFFEE_BEANS]} g of coffee beans")
          appendLine("${result.reserves[Supply.DISPOSABLE_CUPS]} disposable cups")
          append("$${result.reserves[Money]} of money")
        }
    }

  fun fillPrompt(supply: Supply): String =
    when (supply) {
      Supply.WATER -> "Write how many ml of water you want to add:"
      Supply.MILK -> "Write how many ml of milk you want to add:"
      Supply.COFFEE_BEANS -> "Write how many grams of coffee beans you want to add:"
      Supply.DISPOSABLE_CUPS -> "Write how many disposable cups you want to add:"
    }
}
