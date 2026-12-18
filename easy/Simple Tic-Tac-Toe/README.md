# Simple Tic-Tac-Toe

A two-player, command-line Tic-Tac-Toe game written in Kotlin as a [Hyperskill](https://hyperskill.org/) exercise. I used the small problem to explore domain modeling, typed game outcomes, and readable board operations.

## Features

- Start with an empty 3×3 board.
- Alternate turns between X and O.
- Validate numeric coordinates, the 1–3 range, and whether a cell is occupied.
- Print the board after each valid move.
- Detect wins across rows, columns, and both diagonals.
- Detect a draw when no empty cells remain.

## Domain model

`Cell` is a sealed interface implemented by `Empty` and the `Player` enum (`X`, `O`). Each cell exposes a character for display. `GameResult` represents `X_WINS`, `O_WINS`, and `DRAW`, with user-facing text.

The board is defined as `typealias Board = List<MutableList<Cell>>`: the outer list has a fixed shape in normal play, while the inner lists are mutable so moves can update cells. **The board is not immutable.** Instead, win-condition checks are read-only operations on the current board.

## Game flow and win detection

`main()` creates and prints an empty board, then starts a tail-recursive game loop. Each turn reads coordinates, validates them, marks the board, prints it, and checks for a win or draw before switching players.

Win detection is decomposed into small extension functions:

- `aRow(player)` checks complete rows.
- `aCol(player)` checks complete columns.
- `diagDown(player)` and `diagUp(player)` check the diagonals.
- `wins(player)` combines the predicates with logical OR.

This keeps the win rules separate from input and rendering, even though the exercise is implemented in a single source file.

## Kotlin concepts practiced

- Sealed interfaces and enums for a constrained domain
- Extension functions on a board type alias
- Collection predicates such as `any`, `all`, and `contains`
- Tail recursion for turns and retrying invalid coordinates
- Nullable parsing with `toIntOrNull()`
- Destructuring a coordinate pair

## Source layout

The implementation is in `Simple Tic-Tac-Toe (Kotlin)/task/src/tictactoe/Main.kt`.

## Notes

This is a console learning exercise, not a general-purpose game engine. The repository tracks Kotlin source files rather than a complete standalone build setup. The coordinate parser expects two space-separated entries; other malformed input shapes are not comprehensively handled.
