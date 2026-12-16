package q4

class Triangle(color: String, var base: Int, var height: Int) : Shape(color) {
    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle: base = $base, height = $height, color = $color"
    }
}