package ram.papb.praktikumpapb.data.remote.dto

import ram.papb.praktikumpapb.data.model.Student

data class UserDto(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val email: String,
    val university: String
)

fun UserDto.toStudent() = Student(
    id = id,
    name = "$firstName $lastName",
    email = email,
    university = university
)