package cinema

fun main() {
    val ui = ConsoleUI()
    val (rows, cols) = ui.setup()
    val room = Room(rows, cols)
    ui.run(room)
}