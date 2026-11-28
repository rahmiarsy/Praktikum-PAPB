package ram.papb.praktikumpapb.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ram.papb.praktikumpapb.ui.favorites.FavoritesUiState

@Composable
fun FavoritesScreen(
    uiState: FavoritesUiState,
    onOpenDetail: (Long) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Mahasiswa Favorit", style = MaterialTheme.typography.headlineMedium)

        if (uiState.favorites.isEmpty()) {
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text("Belum ada mahasiswa favorit")
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.favorites) { student ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenDetail(student.id) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = student.name, style = MaterialTheme.typography.titleMedium)
                            Text(text = student.email)
                        }
                    }
                }
            }
        }

        OutlinedButton(onClick = onBack) {
            Text("Kembali")
        }
    }
}