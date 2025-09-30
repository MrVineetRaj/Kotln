import kotlin.math.max
import kotlin.math.min

fun findFibonacci(n: Int): Array<Int> {
    val fibs = Array(n + 1) { 0 }
    if (n >= 1) fibs[1] = 1

    for (i in 2..n) {
        fibs[i] = fibs[i - 1] + fibs[i - 2]
    }

    return fibs
}

fun getMinMaxElement(nums:Array<Int>):Array<Int>{
    val ans = arrayOf(Int.MAX_VALUE,Int.MIN_VALUE)

    for (num in nums){
        ans[1] = max(ans[1],num)
        ans[0] = min(ans[0],num)
    }

    return ans
}
fun main() {
    val fibs = findFibonacci(5)
    for (it in fibs) {
        print("$it ")
    }

    println()


    val minMax = getMinMaxElement(arrayOf(1,8,-5,6,-11,5,22,6,-7,28))
    for (it in minMax) {
        print("$it ")
    }

}