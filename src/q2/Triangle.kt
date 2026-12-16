package q2

import kotlin.math.sqrt

class Triangle(var side1: Double, var side2: Double, var side3: Double) : GeometricObject() {

    constructor() : this(1.0, 1.0, 1.0)

    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2
        return sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}