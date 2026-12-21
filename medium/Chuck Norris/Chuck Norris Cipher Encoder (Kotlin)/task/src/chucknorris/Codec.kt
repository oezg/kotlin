package chucknorris

object Codec {
  private const val BIT_WIDTH = 7

  fun encode(input: String): CodecResult {
    val binary =
      input
        .map {
          if (it.code > 127) return CodecResult.Invalid
          it.code.toString(2).padStart(BIT_WIDTH, '0')
        }
        .joinToString("")
    val cipher = Cipher.fromBinaryString(binary) ?: return CodecResult.Invalid
    return CodecResult.Valid(cipher.toUnaryString())
  }

  fun decode(unary: String): CodecResult {
    val cipher = Cipher.fromUnaryString(unary) ?: return CodecResult.Invalid
    val binary = cipher.toBinaryString()
    if (binary.length % BIT_WIDTH != 0) return CodecResult.Invalid
    val text = binary.chunked(BIT_WIDTH).joinToString("") { it.toInt(2).toChar().toString() }
    return CodecResult.Valid(text = text)
  }
}

sealed interface CodecResult {
  data object Invalid : CodecResult

  data class Valid(val text: String) : CodecResult
}
