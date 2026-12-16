package q2

class Rectangle(var width: Double, var height: Double, color: String, filled: Boolean) :
    GeometricObject(color, filled) {

    constructor() : this(1.0, 1.0, "white", false)

    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}