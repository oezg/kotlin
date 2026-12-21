package chucknorris

class ConsoleUI {

  tailrec fun run() {
    println("Please input operation (encode/decode/exit):")
    when (val operation = readln()) {
      "encode" -> encode()
      "decode" -> decode()
      "exit" -> {
        println("Bye!")
        return
      }
      else -> println("There is no '$operation' operation")
    }
    println()
    run()
  }

  private fun encode() {
    println("Input string:")
    val input = readln()
    when (val encoded = Codec.encode(input)) {
      CodecResult.Invalid -> println("Text must contain only ASCII characters.")
      is CodecResult.Valid -> {
        println("Encoded string:")
        println(encoded.text)
      }
    }
  }

  private fun decode() {
    println("Input encoded string:")
    val input = readln()
    when (val decoded = Codec.decode(input)) {
      CodecResult.Invalid -> println("Encoded string is not valid.")
      is CodecResult.Valid -> {
        println("Decoded string:")
        println(decoded.text)
      }
    }
  }
}
