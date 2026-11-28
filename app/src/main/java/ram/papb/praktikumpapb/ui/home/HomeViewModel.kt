package ram.papb.praktikumpapb.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ram.papb.praktikumpapb.data.model.Student
import ram.papb.praktikumpapb.data.preferences.UserPreferencesRepository
import ram.papb.praktikumpapb.data.repository.StudentRepository

class HomeViewModel(
    private val repository: StudentRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var rawStudents: List<Student> = emptyList()

    init {
        viewModelScope.launch {
            val savedQuery = preferencesRepository.lastSearchQuery.first()
            val savedSort = preferencesRepository.sortAscending.first()
            _searchQuery.value = savedQuery
            _uiState.update { it.copy(sortAscending = savedSort) }
            observeSearch()
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun toggleSortAscending() {
        val nextSort = !_uiState.value.sortAscending
        _uiState.update { state ->
            state.copy(
                sortAscending = nextSort,
                students = applySort(rawStudents, nextSort)
            )
        }
        viewModelScope.launch {
            preferencesRepository.saveSortAscending(nextSort)
        }
    }

    @OptIn(FlowPreview::class)
    private fun observeSearch() {
        viewModelScope.launch {
            searchQuery
                .debounce(500)
                .distinctUntilChanged()
                .collectLatest { query ->
                    preferencesRepository.saveLastSearchQuery(query)
                    fetchStudents(query)
                }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            fetchStudents(_searchQuery.value)
        }
    }

    private suspend fun fetchStudents(query: String) {
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        try {
            rawStudents = if (query.isBlank()) {
                repository.getStudents()
            } else {
                repository.searchStudents(query)
            }
            _uiState.update { state ->
                state.copy(
                    students = applySort(rawStudents, state.sortAscending),
                    isLoading = false,
                    errorMessage = null
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _uiState.update { state ->
                state.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Gagal memuat data"
                )
            }
        }
    }

    private fun applySort(list: List<Student>, ascending: Boolean): List<Student> =
        if (ascending) list.sortedBy { it.name } else list

    companion object {
        fun factory(
            repository: StudentRepository,
            preferencesRepository: UserPreferencesRepository
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return HomeViewModel(repository, preferencesRepository) as T
                }
            }
    }
}