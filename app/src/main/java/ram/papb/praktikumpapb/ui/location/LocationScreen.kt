package ram.papb.praktikumpapb.ui.location

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LocationScreen(
    viewModel: LocationViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val coarse = result[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        val fine = result[Manifest.permission.ACCESS_FINE_LOCATION] == true
        if (coarse || fine) {
            viewModel.refreshLocation()
        } else {
            viewModel.onPermissionDenied()
        }
    }

    fun requestOrFetchLocation() {
        if (hasLocationPermission(context)) {
            viewModel.refreshLocation()
        } else {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Lokasi Perangkat", style = MaterialTheme.typography.headlineMedium)

        when (val state = uiState) {
            LocationUiState.Idle -> {
                Text("Lokasi belum diminta. Tekan tombol di bawah untuk mengambil lokasi saat ini.")
                Button(onClick = { requestOrFetchLocation() }) {
                    Text("Ambil Lokasi Saya")
                }
            }

            LocationUiState.Loading -> {
                CircularProgressIndicator()
                Text("Mengambil koordinat lokasi...")
            }

            is LocationUiState.Success -> {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val accessLabel = if (state.location.isPrecise) "Precise" else "Approximate"
                        Text("Jenis Akses: $accessLabel", style = MaterialTheme.typography.titleMedium)
                        Text("Latitude: ${state.location.latitude}")
                        Text("Longitude: ${state.location.longitude}")
                        Text("Accuracy: ${state.location.accuracy ?: 0f} m")
                        Text("Terakhir Diperbarui: ${state.location.updatedAt}")
                    }
                }
                Button(onClick = { requestOrFetchLocation() }) {
                    Text("Perbarui Lokasi")
                }
            }

            is LocationUiState.PermissionDenied -> {
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error
                )
                Button(
                    onClick = {
                        permissionLauncher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_COARSE_LOCATION,
                                Manifest.permission.ACCESS_FINE_LOCATION
                            )
                        )
                    }
                ) {
                    Text("Minta Izin Lagi")
                }
            }

            is LocationUiState.Error -> {
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error
                )
                Button(onClick = { requestOrFetchLocation() }) {
                    Text("Coba Lagi")
                }
            }
        }

        OutlinedButton(onClick = onBack) {
            Text("Kembali")
        }
    }
}

private fun hasLocationPermission(context: Context): Boolean {
    val coarse = ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_COARSE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
    val fine = ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
    return coarse || fine
}