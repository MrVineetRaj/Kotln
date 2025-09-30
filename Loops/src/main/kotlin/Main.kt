fun getMax(a: Int, b: Int) = if (a > b) a else b
fun getMax(vararg numbers: Int): Int {
    var ans = Int.MIN_VALUE
    for (number in numbers) {
        ans = getMax(ans, number)
    }
    return ans
}

fun getSum(vararg numbers: Int): Int {
    var result = 0
    numbers.forEach { result += it }
    return result
}

fun printTable(n: Int) {
//    for(i in 1..10){
//        println("$n x $i = ${n*i}")
//    }

//    for (i in 1 until 11) {
//        println("$n x $i = ${n * i}")
//    }

//    for (i in 10 downTo 1) {
//        println("$n x $i = ${n * i}")
//    }

    // continue and break also exists
    for (i in 10 downTo 1 step 2) { // every for loop has step maybe
        println("$n x $i = ${n * i}")
    }
}

fun outerConcept(){
    var i = 0;
    outer@ while (i < 10){
        var j = 0;
        while(j < 10){
            if( j == 5){
                break@outer // it will break outer loop
            }
            j++;
        }
        i++;
    }
}


fun sumTillN(n:Int):Int{
    var i = 0
    var sum = 0
//    while(i <= n){
//        sum += i
//        i++
//    }
    do{
        sum+=i;
        i++;
    }while(i <= n);
    return sum
}


fun main() {
    println("Max value : ${getMax(5, 2, 5, 6, 7, 8, 9)}")
    println("Sum : ${getSum(5, 2, 5, 6, 7, 8, 9)}")
    println("Sum of n naturals : ${sumTillN(9)}")
    printTable(5)
    outerConcept()
}