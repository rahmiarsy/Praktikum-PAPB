package ram.papb.praktikumpapb.ui.home

import ram.papb.praktikumpapb.data.model.Student

data class HomeUiState(
    val students: List<Student> = emptyList(),
    val sortAscending: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)