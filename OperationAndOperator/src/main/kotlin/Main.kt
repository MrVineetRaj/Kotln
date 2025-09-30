import kotlin.math.pow

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var x: Int = 5; // operand 1
    val y: Int = 3; // operand 2
    val result = x + y; // operation with operator '+'
    println("Result of x + y is : $result")
    /**
     * addition : +
     * substraction : -
     * multiplication :  *
     * dividing : /
     * modulo : %
     * power : base.pow(exponent) :: pow() works on Double (and Float), not on Int directly and you have to import it
     */


    println("Power of x(a int type) to raised to power 3 is : ${x.toDouble().pow(3.0).toInt()}")
    println("Testing some urinary operators")
    println("value of x is $x and on x++ ${x++}") // will print 5 then makes x = 6
    println("value of x is $x and on ++x ${++x}") // first maes x = 7 then prints 7
}