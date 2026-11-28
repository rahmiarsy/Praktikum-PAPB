package ram.papb.praktikumpapb.ui.detail

import ram.papb.praktikumpapb.data.model.Student

data class DetailUiState(
    val student: Student? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)