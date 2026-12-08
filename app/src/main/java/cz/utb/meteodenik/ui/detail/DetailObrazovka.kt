package cz.utb.meteodenik.ui.detail

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun DetailObrazovka(
    viewModel: DetailViewModel = hiltViewModel()
) {
    val mesto by viewModel.mesto.collectAsStateWithLifecycle()

    Scaffold { innerPadding ->
        Text(
            text = "Detail: ${mesto?.nazev ?: "Neznámé"}",
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        )
    }
}