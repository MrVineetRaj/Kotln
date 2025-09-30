fun conditionals(value:Int,marks:Int,day:Int){
    if(value == 0){
        println("value is 0! i guess !")
    }else if(value > 0){
        println("value is positive! i guess !")
    }else{
        println("value is negative! i guess !")
    }

    when (marks) {
        in 0..35 -> println("Grade D")
        in 36..60 -> println("Grade C")
        in 61..80 -> println("Grade B")
        in 81..95-> println("Grade A")
        in 96..100 -> println("Grade A+")
        else -> println("Invalid Marks")
    }

    val result = when (day) {
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        else -> "Invalid"
    }

    val text = if (marks < 100){
        marks
    }else{
        "Invalid Marks"
    }
    println("result $result")
    println("text $text")
}

fun main(){
    conditionals(5,56,2);
}