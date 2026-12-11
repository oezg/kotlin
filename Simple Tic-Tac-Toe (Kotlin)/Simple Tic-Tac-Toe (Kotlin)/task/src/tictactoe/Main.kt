package tictactoe

import kotlin.math.abs

typealias Board = List<List<Cell>>

fun main() {
  val grid = getBoard()
  putBoard(grid)
  putAnalysis(grid)
}

fun getBoard() = readln().chunked(3) { it.map(Cell::of) }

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

enum class Player(override val text: Char) : Cell {
  X('X'),
  O('O'),
}

enum class GameState(private val text: String) {
  DRAW("Draw"),
  X_WINS("X wins"),
  O_WINS("O wins"),
  INCOMPLETE("Game not finished"),
  IMPOSSIBLE("Impossible");

  override fun toString() = text
}

fun putAnalysis(grid: Board) = println(analyze(grid))

fun analyze(grid: Board): GameState {
  val xCount = grid.count(Player.X)
  val oCount = grid.count(Player.O)
  if (abs(xCount - oCount) > 1) return GameState.IMPOSSIBLE

  val xWins = grid.wins(Player.X)
  val oWins = grid.wins(Player.O)
  return when {
    xWins && oWins -> GameState.IMPOSSIBLE
    xWins -> GameState.X_WINS
    oWins -> GameState.O_WINS
    grid.hasEmpty() -> GameState.INCOMPLETE
    else -> GameState.DRAW
  }
}

fun Board.count(player: Player) = sumOf { row -> row.count { it == player } }

fun Board.aRow(player: Player) = any { row -> row.all { it == player } }

fun Board.aCol(player: Player) = indices.any { j -> all { it[j] == player } }

fun Board.diagDown(player: Player) = indices.all { this[it][it] == player }

fun Board.diagUp(player: Player) = indices.all { this[it][lastIndex - it] == player }

fun Board.wins(p: Player) = aRow(p) || aCol(p) || diagDown(p) || diagUp(p)

fun Board.hasEmpty() = any { it.contains(Empty) }

fun putLine(row: List<Cell>) = println("| %c %c %c |".format(row[0].text, row[1].text, row[2].text))

fun putDashes(n: Int) = println("-".repeat(n))
