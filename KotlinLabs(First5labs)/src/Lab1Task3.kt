fun main(){


    do{
        println("Enter First Num")
        val num1 = readLine()?.toDouble()?:0.0;
        println("Enter Second Num")
        val num2 = readLine()?.toDouble()?:0.0;
        println("Choose an operator")
        println("Enter operator")
        println("1.Addition")
        println("2.Subtraction")
        println("3.Multiplication")
        println("4.Division")
        println("5.Exit")
        val choice = readLine()?.toInt() ?: 0
        if(choice ==1 ){
            println("Result is ${num1 + num2}")
        }
        else if(choice ==2 ){
            println("Result is ${num1 - num2}")
        }
        else if(choice ==3 ){
            println("Result is ${num1 * num2}")
        }
        else if (choice ==4 ){
            if(num2>0){
                println("Result is ${num1 / num2}")
            }
            else{
                println("Undefined result")
            }
        }

    }while(choice!=5)
}