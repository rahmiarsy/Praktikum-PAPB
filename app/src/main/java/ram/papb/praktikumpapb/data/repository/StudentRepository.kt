package ram.papb.praktikumpapb.data.repository

import ram.papb.praktikumpapb.data.model.Student
import ram.papb.praktikumpapb.data.source.StudentLocalDataSource

interface StudentRepository {
    fun getStudents(): List<Student>
    fun getStudentById(id: Long): Student?
}

class DefaultStudentRepository(
    private val dataSource: StudentLocalDataSource
) : StudentRepository {
    override fun getStudents(): List<Student> = dataSource.getStudents()
    override fun getStudentById(id: Long): Student? = dataSource.getStudentById(id)
}