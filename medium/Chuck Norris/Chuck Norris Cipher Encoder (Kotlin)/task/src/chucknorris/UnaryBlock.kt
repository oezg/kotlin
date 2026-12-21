package chucknorris

data class UnaryBlock(val bit: Boolean, val count: Int) {
  init {
    require(count > 0)
  }

  fun toUnaryString() = "${if (bit) "0" else "00"} ${"0".repeat(count)}"

  fun toBinaryString() = (if (bit) "1" else "0").repeat(count)

  companion object {
    fun fromBinaryString(block: String): UnaryBlock {
      require(block.isNotEmpty() && block.all { it in "01" && it == block.first() })

      return UnaryBlock(block.first() == '1', block.length)
    }
  }
}
