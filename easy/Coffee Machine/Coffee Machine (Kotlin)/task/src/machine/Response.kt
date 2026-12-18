package machine

sealed interface ActionResult {
  data class SoldCoffee(val sellResult: SellResult): ActionResult
  data class Display(val reserves: Reserve): ActionResult
  data class GaveMoney(val amount: Int): ActionResult
  data class InvalidInput(val message: String): ActionResult
}

sealed interface Prompt {
  data object Action: Prompt
  data object Buy: Prompt
  data class Fill(val supply: Supply): Prompt
}

data class Response(val result: ActionResult?, val nextPrompt: Prompt?) {}