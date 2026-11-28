package ram.papb.praktikumpapb.navigation

object Routes {
    const val HOME = "home"
    const val FAVORITES = "favorites"
    const val LOCATION = "location"
    const val PROFILE = "profile"
    const val ABOUT = "about"
    const val DETAIL = "detail/{studentId}"

    fun detail(studentId: Long): String = "detail/$studentId"
}