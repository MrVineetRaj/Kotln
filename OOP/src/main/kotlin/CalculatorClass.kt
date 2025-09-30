class Calculator {
    companion object {
        fun sum(vararg nums: Int) {
            var sum = 0
            nums.forEach { sum += it }
            println("Sum : $sum")
        }
        fun max(vararg nums: Int) {
            var maxNum = 0
            nums.forEach { maxNum = kotlin.math.max(maxNum,it) }
            println("Max is : $maxNum")
        }
    }
}
