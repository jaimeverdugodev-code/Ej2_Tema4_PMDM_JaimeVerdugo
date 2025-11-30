package com.example.tiendasdecdiz.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.tiendasdecdiz.model.getTiendas
import com.example.tiendasdecdiz.ui.components.TiendaCard

@Composable
fun MainScreen() {
    val tiendas = getTiendas()
    LazyColumn {
        items(tiendas) { tienda ->
            TiendaCard(tienda = tienda)
        }
    }
}
