package ram.papb.praktikumpapb.ui.location

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ram.papb.praktikumpapb.data.location.LocationRepository

class LocationViewModel(
    private val repository: LocationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<LocationUiState>(LocationUiState.Idle)
    val uiState: StateFlow<LocationUiState> = _uiState.asStateFlow()

    fun refreshLocation() {
        viewModelScope.launch {
            _uiState.value = LocationUiState.Loading
            _uiState.value = repository.getCurrentLocation().fold(
                onSuccess = { LocationUiState.Success(it) },
                onFailure = { LocationUiState.Error(it.message ?: "Gagal mengambil lokasi") }
            )
        }
    }

    fun onPermissionDenied() {
        _uiState.value = LocationUiState.PermissionDenied(
            "Izin lokasi ditolak. Aplikasi membutuhkan akses lokasi (Precise atau Approximate) untuk membaca koordinat saat ini."
        )
    }

    companion object {
        fun factory(repository: LocationRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return LocationViewModel(repository) as T
                }
            }
    }
}