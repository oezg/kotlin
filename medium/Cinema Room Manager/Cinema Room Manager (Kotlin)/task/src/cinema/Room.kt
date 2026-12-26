package cinema

class Room(val nRows: Int, val nCols: Int) {
  init {
    require(nRows > 0 && nCols > 0) { "Number of seats must be positive" }
  }

  var income = 0
    private set

  val total = (1..nRows).sumOf { price(it) * nCols }

  private val occupied =
    List(nRows) {
      MutableList(nCols) { false }
    }
  val seats: List<List<Boolean>>
    get() = occupied.map { it.toList() }

  private fun price(row: Int): Int =
    if (nRows * nCols > LARGE_ROOM_THRESHOLD && row > nRows / 2) BACK_ROW_PRICE else FRONT_ROW_PRICE

  fun sell(row: Int, col: Int): SellResult {
    if (row !in 1..nRows || col !in 1..nCols) return SellResult.InvalidPosition
    if (occupied[row - 1][col - 1]) return SellResult.AlreadySold
    occupied[row - 1][col - 1] = true
    val price = price(row)
    income += price
    return SellResult.Success(price)
  }

  val tickets: Int
    get() = occupied.sumOf { row -> row.count { it } }

  fun stats(): Statistics {
    val percentage = tickets * 100.0 / (nRows * nCols)
    return Statistics(nTickets = tickets, percentage = percentage, income = income, total = total)
  }

  private companion object {
    const val LARGE_ROOM_THRESHOLD = 60
    const val FRONT_ROW_PRICE = 10
    const val BACK_ROW_PRICE = 8
  }
}
