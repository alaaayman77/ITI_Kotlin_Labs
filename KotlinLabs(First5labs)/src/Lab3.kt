fun main(){
    val c1 = Complex(real = 3.0, imag = 2.0)
    val c2 = Complex()
    val c3 = Complex(1.5, 4.5)
    val sum = c1 + c3
    val diff = c1 - c3
    c1.print()
    c2.print()
    c3.print()
    sum.print()
    diff.print()

}

class Complex(val real : Double=0.0, val imag : Double) {
    constructor() : this(0.0, 0.0)



    operator fun plus(other: Complex): Complex {
        return Complex(
            real = this.real + other.real,
            imag = this.imag + other.imag
        )
    }

    operator fun minus(other: Complex): Complex {
        return Complex(
            real = this.real - other.real,
            imag = this.imag - other.imag
        )
    }

}

fun Complex.print() {
    println("Complex Num = ${this.real} + ${this.imag}i")
}
