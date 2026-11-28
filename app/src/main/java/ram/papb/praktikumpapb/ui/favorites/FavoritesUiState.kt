package ram.papb.praktikumpapb.ui.favorites

import ram.papb.praktikumpapb.data.model.Student

data class FavoritesUiState(
    val favorites: List<Student> = emptyList()
)