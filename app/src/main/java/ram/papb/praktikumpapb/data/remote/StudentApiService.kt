package ram.papb.praktikumpapb.data.remote

import ram.papb.praktikumpapb.data.remote.dto.UserDto
import ram.papb.praktikumpapb.data.remote.dto.UserResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface StudentApiService {
    @GET("users")
    suspend fun getUsers(@Query("limit") limit: Int = 10): UserResponse

    @GET("users/{id}")
    suspend fun getUser(@Path("id") id: Long): UserDto

    @GET("users/search")
    suspend fun searchUsers(@Query("q") query: String): UserResponse
}