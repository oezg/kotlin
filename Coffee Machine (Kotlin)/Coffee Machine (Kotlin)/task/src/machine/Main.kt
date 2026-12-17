package machine

fun main() {
  val machine =
    CoffeeMachine(water = 400, milk = 540, coffeeBeans = 120, disposableCups = 9, money = 550)
  val controller = MachineController(machine)
  val initialPrompt = controller.turnOn().nextPrompt
  ConsoleUI(controller).run(initialPrompt)
}
