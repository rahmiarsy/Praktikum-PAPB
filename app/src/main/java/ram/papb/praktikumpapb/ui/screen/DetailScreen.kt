package ram.papb.praktikumpapb.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ram.papb.praktikumpapb.ui.detail.DetailUiState

@Composable
fun DetailScreen(
    uiState: DetailUiState,
    onToggleFavorite: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Detail Student", style = MaterialTheme.typography.headlineMedium)

        when {
            uiState.isLoading -> {
                Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            uiState.errorMessage != null -> {
                Text(uiState.errorMessage)
            }
            uiState.student != null -> {
                val student = uiState.student
                Text(student.name, style = MaterialTheme.typography.headlineSmall)
                Text("ID: ${student.id}")
                Text("Email: ${student.email}")
                Text("University: ${student.university}")

                Button(onClick = onToggleFavorite) {
                    Text(
                        if (uiState.isFavorite) "Hapus dari Favorit"
                        else "Simpan ke Favorit"
                    )
                }
            }
        }

        OutlinedButton(onClick = onBack) {
            Text("Kembali")
        }
    }
}