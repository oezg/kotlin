package bot

fun main() {
  greet("Aida", "2024") // change it as you need
  remindName()
  guessAge()
  count()
  test()
  end()
}

fun greet(assistantName: String, birthYear: String) {
  println("Hello! My name is ${assistantName}.")
  println("I was created in ${birthYear}.")
  println("Please, remind me your name.")
}

fun remindName() {
  println("What a great name you have, ${readln()}!")
}

fun readInt() = readln().toInt()

fun guessAge() {
  println("Let me guess your age.")
  println("Enter remainders of dividing your age by 3, 5 and 7.")
  val rem3 = readInt()
  val rem5 = readInt()
  val rem7 = readInt()
  val age = (rem3 * 70 + rem5 * 21 + rem7 * 15) % 105
  println("Your age is ${age}; that's a good time to start programming!")
}

fun count() {
  println("Now I will prove to you that I can count to any number you want.")
  (0..readInt()).forEach { println("$it!") }
}

val question =
  """
  Let's test your programming knowledge.
  Why do we use methods?
  1. To repeat a statement multiple times.
  2. To decompose a program into several small subroutines.
  3. To determine the execution time of a program.
  4. To interrupt the execution of a program.
  """
    .trimIndent()

tailrec fun test() {
  println(question)
  if (readln() == "2") return
  println("Please, try again.")
  test()
}

fun end() {
  println("Congratulations, have a nice day!") // Do not change this text
}
