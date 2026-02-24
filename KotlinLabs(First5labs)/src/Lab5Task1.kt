data class Person1(var name: String, var id: String, var gender: String)
fun main() {

    val personObject1 = Person1("", "", "").let {
        it.name = "Alaa"
        it.gender = "Female"
        it.id = "1"
        println("Using let: ${it.name}")
        it.name.length
    }

    val personObject2 = Person1("", "", "").run {
        name = "Alaa"
        gender = "Female"
        id = "1"
        println("Using run: $name")
        name.length
    }

    val personObject3 = Person1("", "", "").also {
        it.name = "Alaa"
        it.gender = "Female"
        it.id = "1"
        println("Using also: ${it.name}")
        it
    }


    println("let returned: $personObject1")
    println("run returned: $personObject2")
    println("also returned: $personObject3")
}
