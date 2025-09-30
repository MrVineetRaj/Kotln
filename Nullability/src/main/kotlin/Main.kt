fun  nullability(text:String?){
    // problem : null pointer error is thrown in run time not in compile time so when in production our project
    // may  crash hence we use Nullability handling before and

//    println(text!!.length) // it means text is  not null
    println(text?.length)
}
fun main() {
    nullability("nulllll")
}