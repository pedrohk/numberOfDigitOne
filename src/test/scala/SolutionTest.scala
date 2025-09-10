import org.scalatest.funsuite.AnyFunSuite

class SolutionTest extends AnyFunSuite {
  test("countDigitOne with n = 13") {
    assert(Solution.countDigitOne(13) == 6)
  }

  test("countDigitOne with n = 0") {
    assert(Solution.countDigitOne(0) == 0)
  }

  test("countDigitOne with n = 1") {
    assert(Solution.countDigitOne(1) == 1)
  }

  test("countDigitOne with n = 99") {
    assert(Solution.countDigitOne(99) == 20)
  }

  test("countDigitOne with n = 100") {
    assert(Solution.countDigitOne(100) == 21)
  }
}
