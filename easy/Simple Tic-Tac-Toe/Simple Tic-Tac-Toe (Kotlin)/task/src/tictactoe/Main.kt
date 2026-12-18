package tictactoe

typealias Board = List<MutableList<Cell>>

fun main() {
  val grid = emptyBoard()
  putBoard(grid)
  val result = loop(grid, Player.X)
  println(result)
}

fun emptyBoard(): Board {
  return List(3) { MutableList(3) { Empty } }
}

tailrec fun loop(grid: Board, player: Player): GameResult {
  val coordinate = getCoordinates(grid)
  grid.markBoard(coordinate, player)
  putBoard(grid)
  return when {
    grid.wins(player) -> player.wins
    !grid.hasEmpty() -> GameResult.DRAW
    else -> loop(grid, if (player == Player.X) Player.O else Player.X)
  }
}

tailrec fun getCoordinates(grid: Board): Pair<Int, Int> {
  val (x, y) = readln().split(Regex("\\s+")).map { it.toIntOrNull() }
  if (x == null || y == null) {
    println("You should enter numbers!")
    return getCoordinates(grid)
  }
  if (x !in 1..3 || y !in 1..3) {
    println("Coordinates should be from 1 to 3!")
    return getCoordinates(grid)
  }
  if (grid[x - 1][y - 1] != Empty) {
    println("This cell is occupied! Choose another one!")
    return getCoordinates(grid)
  }
  return x - 1 to y - 1
}

fun Board.markBoard(coordinate: Pair<Int, Int>, player: Player) {
  this[coordinate.first][coordinate.second] = player
}

fun putBoard(grid: Board) {
  putDashes(9)
  grid.forEach { putLine(it) }
  putDashes(9)
}

sealed interface Cell {
  val text: Char

  companion object {
    fun of(char: Char): Cell =
      when (char) {
        'X' -> Player.X
        'O' -> Player.O
        else -> Empty
      }
  }
}

data object Empty : Cell {
  override val text = ' '
}

enum class Player(override val text: Char, val wins: GameResult) : Cell {
  X('X', GameResult.X_WINS),
  O('O', GameResult.O_WINS),
}

enum class GameResult(private val text: String) {
  DRAW("Draw"),
  X_WINS("X wins"),
  O_WINS("O wins");
  override fun toString() = text
}

fun Board.aRow(player: Player) = any { row -> row.all { it == player } }

fun Board.aCol(player: Player) = indices.any { j -> all { it[j] == player } }

fun Board.diagDown(player: Player) = indices.all { this[it][it] == player }

fun Board.diagUp(player: Player) = indices.all { this[it][lastIndex - it] == player }

fun Board.wins(p: Player) = aRow(p) || aCol(p) || diagDown(p) || diagUp(p)

fun Board.hasEmpty() = any { it.contains(Empty) }

fun putLine(row: List<Cell>) = println("| %c %c %c |".format(row[0].text, row[1].text, row[2].text))

fun putDashes(n: Int) = println("-".repeat(n))
