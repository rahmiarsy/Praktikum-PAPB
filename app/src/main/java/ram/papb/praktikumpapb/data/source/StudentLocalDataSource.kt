package ram.papb.praktikumpapb.data.source

import ram.papb.praktikumpapb.data.model.Student

class StudentLocalDataSource {
    private val students = listOf(
        Student(245150200111001L, "Allestria Casan", "Sistem Informasi", 2026),
        Student(245150200111002L, "Sky Night", "Pendidikan Teknologi Informasi", 2022),
        Student(245150200111003L, "Felix Night", "Teknologi Informasi", 2024),
        Student(245150200111004L, "Regrey Amy", "Teknik Komputer", 2024),
        Student(245150200111005L, "Kurian Casan", "Teknik Informatika", 2024)
    )
    fun getStudents(): List<Student> = students
    fun getStudentById(id: Long): Student? = students.find { it.id == id }
}