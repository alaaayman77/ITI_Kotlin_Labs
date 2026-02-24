fun main(){
    val num: Number = ByThrees()
    for(i in 1..5){
        num.next()
        println(num.getValue())
    }
    num.reset()
    println("After reset: ${num.getValue()}")
}

interface Number {

    fun getValue(): Int

    fun next()

    fun reset()
}
class ByThrees : Number {

     private var value = 0

    override fun getValue(): Int {
        return value
    }

    override fun next() {
        value += 3
    }

    override fun reset() {
        value = 0
    }
}
