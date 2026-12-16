package q3

open class Person(var name: String, var address: String) {

    override fun toString(): String {
        return "$name($address)"
    }

}



fun main(){
    val student = Student("Ali", "Cairo")
    student.addCourseGrade("Math", 90)
    student.addCourseGrade("OOP", 85)
    println(student)
    student.printGrades()
    println("Average = ${student.getAverageGrades()}")

    val teacher = Teacher("Mona", "Giza")
    println(teacher)
    println(teacher.addCourse("Kotlin"))
    println(teacher.addCourse("Kotlin"))
    println(teacher.removeCourse("Kotlin"))
    println(teacher.removeCourse("Kotlin"))
}