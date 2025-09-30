class User(name:String,var age:Int){  // when passing values here it is called primary constructor
    private var name:String
    var favoriteMovie:String = "";
    init {
        println("$name user initialized")
        val isValidName = name.lowercase().startsWith('a')
        if(isValidName){
            this.name = name
        }else{
            this.name  ="User"
            println("Invalid Name ! \nName do not starts with A or a...\n")
        }
    }

    constructor(name:String):this(name,0) {
        println("From second constructor")
    }


    fun getUser(){
        println("Name : ${this.name}\nAge : ${this.age}\nFavorite Movie : ${this?.favoriteMovie}");
    }
}
