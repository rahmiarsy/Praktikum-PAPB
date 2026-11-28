package ram.papb.praktikumpapb.ui.detail

import ram.papb.praktikumpapb.data.model.Student

data class DetailUiState(
    val isLoading: Boolean = false,
    val student: Student? = null,
    val isFavorite: Boolean = false,
    val errorMessage: String? = null
)