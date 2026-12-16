package q2

open class GeometricObject(var color: String, var filled: Boolean) {

    constructor() : this("white", false)

    override fun toString(): String {
        return "GeometricObject: color = $color, filled = $filled"
    }
}



fun main(){
    val triangle = Triangle(3.0, 4.0, 5.0)
    println(triangle)
    println("Area = ${triangle.getArea()}, Perimeter = ${triangle.getPerimeter()}")

    val rectangle = Rectangle(2.0, 3.0, "red", true)
    println(rectangle)
    println("Area = ${rectangle.getArea()}, Perimeter = ${rectangle.getPerimeter()}")
}