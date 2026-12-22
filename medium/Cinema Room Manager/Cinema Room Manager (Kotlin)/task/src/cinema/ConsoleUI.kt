package cinema

class ConsoleUI {
  fun run() {
    println("Enter the number of rows:")
    val nRows = readln().toInt()
    println("Enter the number of seats in each row:")
    val nCols = readln().toInt()
    println()
    println("Cinema:")
    val cinema = Manager(nRows, nCols)
    println(cinema.display())
    println()
    println("Enter a row number:")
    val rowNumber = readln().toInt()
    println("Enter a seat number in that row:")
    val seatNumber = readln().toInt()
    println()
    val ticketPrice = cinema.price(rowNumber)
    println("Ticket price: $$ticketPrice")
    println()
    println("Cinema:")
    cinema.book(rowNumber, seatNumber)
    println(cinema.display())
  }
}
