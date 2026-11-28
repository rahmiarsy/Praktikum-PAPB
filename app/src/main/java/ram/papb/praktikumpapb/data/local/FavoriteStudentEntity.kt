package ram.papb.praktikumpapb.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_students")
data class FavoriteStudentEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val email: String,
    val university: String
)