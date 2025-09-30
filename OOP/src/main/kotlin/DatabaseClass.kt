// singleton database

//class Database private constructor() {
//    companion object {
//        private var instance: Database? = null
//
//        fun getInstance():Database? {
//            if (instance == null) {
//                instance = Database()
//            }
//            return instance
//        }
//    }
//}

object Database {
    init {
        println("Database created")
    }
}
