package cinema

class ConsoleUI {
  fun run() {
    println("Enter the number of rows:")
    val nRows = readln().toInt()
    println("Enter the number of seats in each row:")
    val nCols = readln().toInt()
    println("Total income:")
    val income = calculate(nRows, nCols)
    println("$$income")
  }

  fun calculate(nRows: Int, nCols: Int): Int {
    val n = nRows * nCols
    if (n <= 60) return n * 10
    val a = nRows / 2
    val b = nRows - a
    return nCols * (a * 10 + b * 8)
  }
}
