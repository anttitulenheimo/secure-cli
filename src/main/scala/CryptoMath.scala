
object CryptoMath {

    //Modulo that returns a positive integer
    def mod(a: Int, n: Int) = {
        ((a % n) + n) % n
    }

    // Basic Euclidian Algorithm for gdc
    @annotation.tailrec
    def gcd(a: Int, b: Int): Int = {
        if b == 0 then
            a
        else
            val r = a % b
            gcd(b, r)
    }
}
