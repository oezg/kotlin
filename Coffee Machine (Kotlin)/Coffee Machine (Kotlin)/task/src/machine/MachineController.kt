package machine

class MachineController(private val machine: CoffeeMachine) {
  private var state: MachineState = MachineState.Off

  private fun respond(result: ActionResult? = null): Response {
    val prompt =
      when (val current = state) {
        MachineState.Off -> null
        MachineState.Action -> Prompt.Action
        MachineState.Coffee -> Prompt.Buy
        is MachineState.Filling -> Prompt.Fill(current.supply)
      }
    return Response(result, prompt)
  }

  fun turnOn(): Response {
    require(state == MachineState.Off)
    return transitionTo(MachineState.Action)
  }

  fun handle(input: String): Response =
    when (val current = state) {
      MachineState.Action -> act(Action.entries.find { it.name.lowercase() == input })
      MachineState.Coffee -> coffeeMenu(parseCoffeeOption(input))
      is MachineState.Filling -> fill(current.supply, input.toIntOrNull())
      MachineState.Off -> error("Machine is turned off")
    }

  private fun fill(supply: Supply, amount: Int?): Response {
    if (amount == null || amount < 0) return invalid("Amount must be non-negative integer")
    machine.fill(supply, amount)

    return transitionTo(
      when (supply) {
        Supply.WATER -> MachineState.Filling(Supply.MILK)
        Supply.MILK -> MachineState.Filling(Supply.COFFEE_BEANS)
        Supply.COFFEE_BEANS -> MachineState.Filling(Supply.DISPOSABLE_CUPS)
        Supply.DISPOSABLE_CUPS -> MachineState.Action
      },
    )
  }

  private fun coffeeMenu(choice: CoffeeOption?): Response =
    when (choice) {
      CoffeeOption.Back -> transitionTo(MachineState.Action)
      is CoffeeOption.Select ->
        transitionTo(
          MachineState.Action,
          ActionResult.SoldCoffee(machine.sell(choice.coffee)),
        )
      null -> invalid("Coffee Option must be one of 1, 2, 3 or back")
    }

  private fun invalid(message: String): Response =
    respond(result = ActionResult.InvalidInput(message))

  private fun act(action: Action?): Response =
    when (action) {
      Action.EXIT -> transitionTo(MachineState.Off)
      Action.BUY -> transitionTo(MachineState.Coffee)
      Action.REMAINING -> respond(ActionResult.Display(reserves = machine.reserves))
      Action.FILL -> transitionTo(MachineState.Filling(supply = Supply.WATER))
      Action.TAKE -> respond(ActionResult.GaveMoney(amount = machine.take()))
      null -> invalid("Action must be one of buy, fill, take, remaining or exit")
    }

  private fun transitionTo(newState: MachineState, result: ActionResult? = null): Response {
    state = newState
    return respond(result)
  }

  private fun parseCoffeeOption(input: String): CoffeeOption? =
    when (input) {
      "1" -> CoffeeOption.Select(Coffee.ESPRESSO)
      "2" -> CoffeeOption.Select(Coffee.LATTE)
      "3" -> CoffeeOption.Select(Coffee.CAPPUCCINO)
      "back" -> CoffeeOption.Back
      else -> null
    }
}
