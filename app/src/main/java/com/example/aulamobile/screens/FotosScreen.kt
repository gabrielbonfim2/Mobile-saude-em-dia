package com.example.aulatelas.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.aulamobile.network.FotosState
import com.example.aulamobile.network.FotosViewModel

@Composable
fun FotosScreen(modifier: Modifier = Modifier, vm: FotosViewModel = viewModel()) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val state = vm.state) {
            FotosState.Loading -> CircularProgressIndicator()

            FotosState.Error -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Não foi possível carregar as fotos.")
                Button(onClick = vm::load) { Text("Tentar de novo") }
            }

            is FotosState.Success -> LazyVerticalGrid(
                columns = GridCells.Adaptive(150.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.photos, key = { it.id }) { photo ->
                    Card(shape = RoundedCornerShape(12.dp)) {
                        AsyncImage(
                            // O Android bloqueia http, então troca por https
                            model = photo.imgSrc.replaceFirst("http://", "https://"),
                            contentDescription = "Foto de Marte",
                            contentScale = ContentScale.Crop,
                            placeholder = ColorPainter(Color.LightGray),
                            error = ColorPainter(Color.Gray),
                            modifier = Modifier.fillMaxWidth().aspectRatio(1f)
                        )
                    }
                }
            }
        }
    }
}
