fun main() {
    println("Get Max ${getMax(5, 3)}")
//    println(getMax(5.0,3)) : Invalid statement
    println(getMax(5.0, 3.0))
    println(getMax(5,4,1,3,5,8,0,15,22,6,-5,60,3))


    println(factorial(3))
    println(factorial())
    sendMessage("OpenAI","Hello")
sendMessage(message = "Hello")
}

fun getMax(a: Int, b: Int) = if (a > b) a else b

// function overloading
fun getMax(a: Double, b: Double) = if (a > b) a else b

// recursion
fun factorial(n: Int = 6): Int {
    if (n == 1) {
        return 1
    }
    return n * factorial(n - 1)
}
// default parameters
fun sendMessage(name:String="Alexa",message:String = ""){
    println("Name $name and Message is $message")
}

// vararg
fun getMax(vararg numbers:Int):Int{
    var ans = Int.MIN_VALUE;
    for (number in numbers){
        ans = getMax(ans,number);
    }
    return ans;
}