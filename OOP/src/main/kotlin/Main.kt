import javax.xml.crypto.Data

fun main() {
    testingDirectionEnumClass()
}

fun testingDirectionEnumClass(){

    for(direction in Direction.values()){
        println("${direction.name}, ${direction.direction}, ${direction.distance}")
    }
    val eastDirection = Direction.EAST.direction
    val westDirection = Direction.wEsT
    println(eastDirection)
    println(westDirection)
}

fun testingDatabaseClass(){
    val databaseInstance1 = Database
    val databaseInstance2 = Database

    println(databaseInstance1)
    println(databaseInstance2)

}

fun testingCalculatorClass(){
    Calculator.sum(1,2,3,4,6)
    Calculator.max(1,2,3,4,6)
}

fun testingUserClass(){
    val user1  = User("Vineet")
    val user2  by lazy {  User("Raj",23) }

    println("______")
    user2.getUser() // user2 will be initialized when this statement is called
}

fun testingVehicleClass(){
    val firstVehicle = Vehicle(40.0,6.0)
    println("TankSize is ${firstVehicle.getTankSize()}")
    firstVehicle.moveVehicle(5.0)
    firstVehicle.addFuel(2.0)
    println("currState is ${firstVehicle.getCurrState()}")
    firstVehicle.addFuel(3.0)
    println("currState is ${firstVehicle.getCurrState()}")
    firstVehicle.moveVehicle(23.5)
    println("currState is ${firstVehicle.getCurrState()}")
}
