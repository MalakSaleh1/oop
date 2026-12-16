package q4

abstract class Shape(var color: String) {
    abstract fun getArea(): Double

    override fun toString(): String {
        return "Shape: color = $color"
    }
}


fun main(){
    val shapes: List<Shape> = listOf(
        Rectangle("blue", 4, 5),
        Triangle("green", 6, 3)
    )
    for (shape in shapes) {
        println(shape)
        println("Area = ${shape.getArea()}")
    }
}


