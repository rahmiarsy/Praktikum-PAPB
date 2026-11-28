package ram.papb.praktikumpapb.ui.location

import ram.papb.praktikumpapb.data.location.DeviceLocation

sealed interface LocationUiState {
    data object Idle : LocationUiState
    data object Loading : LocationUiState
    data class Success(val location: DeviceLocation) : LocationUiState
    data class PermissionDenied(val message: String) : LocationUiState
    data class Error(val message: String) : LocationUiState
}