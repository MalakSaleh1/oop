package q4

class Rectangle(color: String, var length: Int, var width: Int) : Shape(color) {
    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle: length = $length, width = $width, color = $color"
    }
}