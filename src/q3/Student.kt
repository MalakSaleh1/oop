package q3

class Student(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    override fun toString(): String {
        return "Student: $name($address)"
    }

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in 0 until courses.size) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (grades.size == 0) {
            return 0.0
        }
        var sum = 0
        for (i in 0 until grades.size) {
            sum = sum + grades[i]
        }
        return sum.toDouble() / grades.size
    }
}