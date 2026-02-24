

fun main(){
    val rectangle = Rectangle(4.0, 5.0)
    val circle = Circle(3.0)
    val triangle = Triangle(6.0, 2.0)
    val picture = Picture()
    println("Rectangle is ${rectangle.calcArea()}")
    println("Circle is ${circle.calcArea()}")
    println("Triangle is ${triangle.calcArea()}")



    println("Total Area = ${picture.sumAreas(rectangle, circle, triangle)}")
}

abstract class Shape( dim : Double){
    var dim: Double = dim
        get() {
            return field
        }
        set(value) {
            field = if (value > 0) value else 1.0
        }
    abstract fun calcArea():Double

}

class Rectangle(dim: Double, height: Double) : Shape(dim) {

    var height: Double = height
        get() {
            return field
        }
        set(value) {
            field = if (value > 0) value else 1.0
        }

    override fun calcArea(): Double {
        return dim * height
    }
}

class Circle(  radius: Double) : Shape(radius) {
    var radius: Double = radius
        get() {
            return field
        }
        set(value) {
            field = if (value > 0) value else 1.0
        }
    override fun calcArea(): Double {
        return 3.14 * radius * radius
    }
}

class Triangle(dim: Double, height: Double) : Shape(dim) {

    var height: Double = height
        set(value) {
            field = if (value > 0) value else 1.0
        }
        get() {
            return field
        }

    override fun calcArea(): Double {
        return (dim * height) / 2
    }


}

class Picture {

    fun sumAreas(s1: Shape, s2: Shape, s3: Shape): Double {
        return s1.calcArea() + s2.calcArea() + s3.calcArea()
    }
}


