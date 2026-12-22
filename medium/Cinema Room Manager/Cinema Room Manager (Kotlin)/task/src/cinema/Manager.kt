package cinema

class Manager(val nRows: Int, val nCols: Int) {
  private val cinema = List(nRows) { MutableList(nCols) { false } }

  fun display() = buildString {
    appendLine("  " + (1..nCols).joinToString(" "))
    (1..nRows).forEach { row ->
      append("$row ")
      appendLine(cinema[row - 1].joinToString(" ") { if (it) "B" else "S" })
    }
  }

  fun price(row: Int) = if (nRows * nCols > 60 && row > nRows / 2) 8 else 10

  fun book(row: Int, col: Int) {
    cinema[row - 1][col - 1] = true
  }
}
