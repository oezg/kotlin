package encryptdecrypt

import java.io.File

fun main(args: Array<String>) {
  val defaults = mapOf("-mode" to "enc", "-key" to "0", "-alg" to "shift")
  val options = defaults + args.toList().chunked(2).associate { it.first() to it.last() }
  val text = options["-data"] ?: File(options.getValue("-in")).readText()
  val key = options.getValue("-key").toInt()
  val offset = if (options["-mode"] == "enc") key else -key
  val alg = if (options["-alg"] == "shift") shift(offset % 26) else { ch: Char -> ch + offset }
  val cipher = text.map(alg).joinToString("")
  options["-out"]?.also { File(it).writeText(cipher) } ?: println(cipher)
}

private fun shift(offset: Int): (Char) -> Char = {
  when (it) {
    in 'a'..'z' -> 'a' + (it - 'a' + offset).mod(26)
    in 'A'..'Z' -> 'A' + (it - 'A' + offset).mod(26)
    else -> it
  }
}
