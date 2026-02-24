//fun main() {
//
//    for (row in 1..6) {
//        for (star in 1..row) {
//            print("*")
//        }
//        println()
//    }
//
//}
//
fun main() {



    for (row in 1..6) {

        for (space in 1..(6 - row)) {
            print(" ")
        }

        for (star in 1..row) {
            print("* ")
        }

        println()
    }
}
