typealias Operation = (Double, Double) -> Double

fun calculator(a: Double, b: Double, op: Operation): Double {
    return op(a, b)
}

fun main() {
    while (true) {
        println("--- Simple Calculator ---")
        println("1. Addition")
        println("2. Subtraction")
        println("3. Multiplication")
        println("4. Division")
        println("5. Exit")
        print("Choose an option: ")
        val choice = readLine()?.toInt()

        if (choice == 5) {
            println("Exiting calculator. Goodbye!")
            break
        }

        print("Enter first number: ")
        val num1 = readLine()?.toDoubleOrNull() ?: 0.0
        print("Enter second number: ")
        val num2 = readLine()?.toDoubleOrNull() ?: 0.0

        val result = when (choice) {
            1 -> calculator(num1, num2) { x, y -> x + y }
            2 -> calculator(num1, num2) { x, y -> x - y }
            3 -> calculator(num1, num2) { x, y -> x * y }
            4 -> {
                if (num2 == 0.0) {
                    println("Cannot divide by zero!")
                    continue
                } else calculator(num1, num2) {
                    x, y -> x / y
                }
            }
            else -> {
                println("Invalid option. Try again.")
                continue
            }
        }

        println("Result = $result")
    }
}
