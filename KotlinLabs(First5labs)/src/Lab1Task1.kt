//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print("Enter your name: ")
    var name : String? = readLine()
    name = name.takeIf { it!=null && it.isNotEmpty() } ?: "Guest"
    val greeting : String = if(name == "Guest") "Hello Please enter your name"  else "Hello $name"
    println("$greeting")

}