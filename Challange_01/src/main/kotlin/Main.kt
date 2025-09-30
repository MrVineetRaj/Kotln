fun evenNumInRange(n:Int){
    for(i in 1..n){
        if(i%2 == 0){
            print("$i ")
        }
    }
}


fun main() {
    evenNumInRange(10)
}