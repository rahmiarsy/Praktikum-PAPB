package ram.papb.praktikumpapb.data.remote

import ram.papb.praktikumpapb.data.remote.dto.UserDto

class StudentRemoteDataSource(
    private val api: StudentApiService
) {
    suspend fun getStudents(): List<UserDto> = api.getUsers(limit = 10).users

    suspend fun getStudent(id: Long): UserDto = api.getUser(id)

    suspend fun searchStudents(query: String): List<UserDto> = api.searchUsers(query).users
}