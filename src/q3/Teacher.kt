package q3

class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    override fun toString(): String {
        return "Teacher: $name($address)"
    }

    fun addCourse(course: String): Boolean {
        if (course in courses) {
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (course !in courses) {
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }
}