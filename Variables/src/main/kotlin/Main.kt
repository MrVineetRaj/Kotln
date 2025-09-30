//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun variableItAndString(){
    /*
    * Var is like let in js
    * Val is like const in js
    * We can also define types like ts
    * */
    //    val userName  = "Vineet Rai";
    var userName:String  = "Vineet Rai"; // like a let value
    userName = "Priyanshu Kumar"

    /*
    * Byte
    * Short
    * Int is 10^9  : Default
    * Long  i is 10^18
    * */
    val specialCode: Long = 85484165454351;   // like a constant value

    println("Hello from Universe!\n$userName with special code $specialCode");
    println("You must know that max value of \nByte is ${Byte.MAX_VALUE}\nShort is ${Short.MAX_VALUE}\nInt is ${Int.MAX_VALUE}\nLong is ${Long.MAX_VALUE}")
}
fun variableFloat(){
    // Float values
    /*
    * Float values : precision is around  7 to 8  : To use must add F or f at last of decimal value
    * Double Value : precision is around  16 to 17  : Default value for decimals
    * */
    val floatValue = 5.24675f;

    println("My Float is : $floatValue")
    println("Range of ")
    println("Float  : ${Float.MIN_VALUE} to ${Float.MAX_VALUE}  ")
    println("Double : ${Double.MIN_VALUE} to ${Double.MAX_VALUE}")
}
fun variableCharAndBoolean(){
    val userChar: Char = 'c';
    val isLoggedIn: Boolean = true
}

fun main() {
    //    variableItAndString()
    //    variableFloat();
    //    variableCharAndBoolean()
}