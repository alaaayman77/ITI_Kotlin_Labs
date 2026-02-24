fun main(){
    println("Enter your first name:")
    val firstName : String? = readLine()
    .takeIf { it!=null && it.isNotEmpty() } ?: "Hello"


    println("Enter your second name:")
    val secondName : String? = readLine()
    .takeIf { it!=null && it.isNotEmpty() } ?: "Guest"

    val fullName : String? = if(firstName == "Hello" || secondName == "Guest")  "Hello Guest" else  " $firstName  $secondName"
    println("$fullName")

}