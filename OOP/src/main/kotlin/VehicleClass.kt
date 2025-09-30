
class Vehicle {
    private var maxFuel = 0.0
    private var currFuel = 0.0
    private var mileage = 0.0

    constructor(tankSize: Double, vehicleMileage:Double) {
        maxFuel = tankSize
        mileage = vehicleMileage
    }

    constructor(tankSize: Double,vehicleMileage:Double, initialState: Double) {
        maxFuel = tankSize
        mileage = vehicleMileage
        currFuel = if (initialState >= tankSize) tankSize else initialState
    }

    fun addFuel(fuel: Double) {
        if (currFuel == maxFuel) println("Fuel tank is full")
        if (fuel > maxFuel - currFuel) {
            val extraFuel = fuel - (maxFuel - currFuel)
            println("After adding ${fuel - extraFuel} ltr  of fuel $extraFuel ltr fuel overflowed")
            currFuel = maxFuel
        } else {
            currFuel += fuel;
            println("Added $fuel ltr fuel to container")
        }
    }

    fun moveVehicle(dist: Double) {
        val fuelRequired = dist/mileage;

        if(fuelRequired > currFuel){
            val distanceTraveled = (currFuel*mileage);
            println("After traveling $distanceTraveled km fuel tank is empty")
            currFuel=0.0
        }else{
            currFuel-=fuelRequired
            println("Now you have $currFuel ltr of fuel")
        }
    }

    fun getTankSize(): Double {
        return maxFuel
    }

    fun getCurrState(): Double {
        return currFuel
    }

}

