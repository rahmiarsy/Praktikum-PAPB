package ram.papb.praktikumpapb.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ram.papb.praktikumpapb.data.local.FavoriteStudentDao
import ram.papb.praktikumpapb.data.local.FavoriteStudentEntity
import ram.papb.praktikumpapb.data.model.Student

class FavoriteRepository(
    private val dao: FavoriteStudentDao
) {
    fun observeIsFavorite(id: Long): Flow<Boolean> = dao.observeIsFavorite(id)

    fun observeFavorites(): Flow<List<Student>> =
        dao.observeFavorites().map { list ->
            list.map { entity ->
                Student(
                    id = entity.id,
                    name = entity.name,
                    email = entity.email,
                    university = entity.university
                )
            }
        }

    suspend fun add(student: Student) {
        dao.insert(
            FavoriteStudentEntity(
                id = student.id,
                name = student.name,
                email = student.email,
                university = student.university
            )
        )
    }

    suspend fun remove(id: Long) {
        dao.deleteById(id)
    }
}