import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class CryptoMathSpec extends AnyFlatSpec with Matchers {

    // mod-function
    "mod" should "calculate positive integers normally" in {
        // 10 % 3 = 1
        CryptoMath.mod(10, 3) shouldEqual 1
        // 257 % 256 = 1
        CryptoMath.mod(257, 256) shouldEqual 1
    }

    "mod" should "calculate negative integers correctly" in {
        // Should return 251 not -5 like the scala % would return
        CryptoMath.mod(-5, 256) shouldEqual 251
        
        CryptoMath.mod(-1, 256) shouldEqual 255
    }

    // gdc-function
    "gcd" should "find the gcd correctly" in {
        // 12 = 3 * 4, 15 = 3 * 5 ->  3
        CryptoMath.gcd(12, 15) shouldEqual 3
    }

    "gdc" should "find coprime" in {
        // 9 and 256 don't have gdc
        CryptoMath.gcd(9, 256) shouldEqual 1
    }
}