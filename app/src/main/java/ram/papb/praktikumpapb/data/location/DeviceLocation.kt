package ram.papb.praktikumpapb.data.location

data class DeviceLocation(
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float? = null,
    val isPrecise: Boolean = false,
    val updatedAt: String = ""
)