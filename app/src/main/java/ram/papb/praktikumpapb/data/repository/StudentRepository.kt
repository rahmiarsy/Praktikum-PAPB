package ram.papb.praktikumpapb.data.repository

import ram.papb.praktikumpapb.data.model.Student
import ram.papb.praktikumpapb.data.remote.StudentRemoteDataSource
import ram.papb.praktikumpapb.data.remote.dto.toStudent

interface StudentRepository {
    suspend fun getStudents(): List<Student>
    suspend fun getStudent(id: Long): Student
    suspend fun searchStudents(query: String): List<Student>
}

class DefaultStudentRepository(
    private val remoteDataSource: StudentRemoteDataSource
) : StudentRepository {
    override suspend fun getStudents(): List<Student> =
        remoteDataSource.getStudents().map { it.toStudent() }

    override suspend fun getStudent(id: Long): Student =
        remoteDataSource.getStudent(id).toStudent()

    override suspend fun searchStudents(query: String): List<Student> =
        remoteDataSource.searchStudents(query).map { it.toStudent() }
}