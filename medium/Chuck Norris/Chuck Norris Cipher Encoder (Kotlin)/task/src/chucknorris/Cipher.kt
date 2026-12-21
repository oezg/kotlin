package chucknorris

class Cipher private constructor(private val blocks: List<UnaryBlock>) {

  fun toUnaryString() = blocks.joinToString(" ") { it.toUnaryString() }

  fun toBinaryString() = blocks.joinToString("") { it.toBinaryString() }

  companion object {
    private val unaryPattern = Regex("0+|1+")
    private val nonBinary = Regex("[^01]")

    fun fromBinaryString(binary: String): Cipher? {
      if (binary.isEmpty() || binary.contains(nonBinary)) return null

      val blocks =
        unaryPattern.findAll(binary).map { UnaryBlock.fromBinaryString(it.value) }.toList()
      return Cipher(blocks)
    }

    fun fromUnaryString(unary: String): Cipher? {
      if (!unary.all { it in " 0" }) return null
      val parts = unary.split(' ')
      if (parts.size % 2 == 1) return null
      val unaryBlocks =
        parts.chunked(2).map { (prefix, repetition) ->
          if (repetition.isEmpty()) return null

          when (prefix) {
            "0" -> UnaryBlock(true, repetition.length)
            "00" -> UnaryBlock(false, repetition.length)
            else -> return null
          }
        }
      return Cipher(unaryBlocks)
    }
  }
}
