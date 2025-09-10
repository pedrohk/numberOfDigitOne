object Solution {
  def countDigitOne(n: Int): Int = {
    var count = 0
    var factor = 1
    var num = n

    while (num / factor != 0) {
      val lower = num - (num / factor) * factor
      val curr = (num / factor) % 10
      val higher = num / (factor * 10)

      if (curr == 0) {
        count += higher * factor
      } else if (curr == 1) {
        count += higher * factor + lower + 1
      } else {
        count += (higher + 1) * factor
      }

      factor *= 10
    }

    count
  }
}

