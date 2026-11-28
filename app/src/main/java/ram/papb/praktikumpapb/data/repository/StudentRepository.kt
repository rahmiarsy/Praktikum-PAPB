package ram.papb.praktikumpapb.data.repository

import ram.papb.praktikumpapb.data.model.Student
import ram.papb.praktikumpapb.data.remote.StudentRemoteDataSource
import ram.papb.praktikumpapb.data.remote.dto.toStudent

interface StudentRepository {
    fun getStudents(callback: (Result<List<Student>>) -> Unit)
    fun getStudent(id: Long, callback: (Result<Student>) -> Unit)
    fun searchStudents(query: String, callback: (Result<List<Student>>) -> Unit)
}

class DefaultStudentRepository(
    private val remoteDataSource: StudentRemoteDataSource
) : StudentRepository {
    override fun getStudents(callback: (Result<List<Student>>) -> Unit) {
        remoteDataSource.getStudents { result ->
            callback(result.map { users -> users.map { it.toStudent() } })
        }
    }

    override fun getStudent(id: Long, callback: (Result<Student>) -> Unit) {
        remoteDataSource.getStudent(id) { result ->
            callback(result.map { it.toStudent() })
        }
    }

    override fun searchStudents(query: String, callback: (Result<List<Student>>) -> Unit) {
        remoteDataSource.searchStudents(query) { result ->
            callback(result.map { users -> users.map { it.toStudent() } })
        }
    }
}