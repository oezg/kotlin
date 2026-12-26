package cinema

class ConsoleUI {

  private val menuText =
    """
    1. Show the seats
    2. Buy a ticket
    3. Statistics
    0. Exit
    """
      .trimIndent()

  private val statsTemplate =
    """
    Number of purchased tickets: %d
    Percentage: %.2f%%
    Current income: $%d
    Total income: $%d
    """
      .trimIndent()


  fun setup(): Pair<Int, Int> {
    println("Enter the number of rows:")
    val nRows = readln().toInt()
    println("Enter the number of seats in each row:")
    val nSeats = readln().toInt()
    println()
    return nRows to nSeats
  }

  tailrec fun run(room: Room) {
    when (menu()) {
      Menu.EXIT -> return
      Menu.SHOW -> show(room)
      Menu.BUY -> buy(room)
      Menu.STATISTICS -> stats(room)
    }
    println()
    run(room)
  }

  private fun stats(room: Room) {
    val stat: Statistics = room.stats()
    println(statsTemplate.format(stat.nTickets, stat.percentage, stat.income, stat.total))
  }

  private fun show(room: Room) {
    println("Cinema:")
    println("  " + (1..room.nCols).joinToString(" "))
    room.seats.forEachIndexed { index, row ->
      val seats = row.joinToString(" ") {if (it) "B" else "S"}
      println("${index+1} $seats")
    }
  }

  private tailrec fun buy(room: Room) {
    println("Enter a row number:")
    val row = readln().toInt()
    println("Enter a seat number in that row:")
    val col = readln().toInt()
    println()
    when (val result = room.sell(row, col)) {
      SellResult.InvalidPosition -> {
        println("Wrong input!")
        buy(room)
      }
      SellResult.AlreadySold -> {
        println("That ticket has already been purchased!")
        buy(room)
      }
      is SellResult.Success -> {
        println("Ticket price: $${result.price}")
      }
    }
  }

  private tailrec fun menu(): Menu {
    println(menuText)
    val choice = readln()
    println()
    return when (choice) {
      "0" -> Menu.EXIT
      "1" -> Menu.SHOW
      "2" -> Menu.BUY
      "3" -> Menu.STATISTICS
      else -> {
        println("You must enter 0, 1, 2 or 3")
        menu()
      }
    }
  }
}
