package com.example.tiendasdecdiz.ui.components

import android.media.MediaPlayer
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.tiendasdecdiz.R
import com.example.tiendasdecdiz.model.Tienda
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun TiendaCard(tienda: Tienda) {
    var expanded by remember { mutableStateOf(false) }
    val transition = updateTransition(targetState = expanded, label = "transition")

    val cardElevation by transition.animateDp(label = "card elevation") { isExpanded ->
        if (isExpanded) 8.dp else 4.dp
    }

    val cardShadowColor by transition.animateColor(label = "card shadow color") { isExpanded ->
        if (isExpanded) Color.Red else Color.Black
    }

    val infiniteTransition = rememberInfiniteTransition(label = "infinite transition")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (tienda.oferta) 1.02f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "scale"
    )

    val offsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .padding(8.dp)
            .scale(scale)
            .fillMaxWidth()
            .offset { IntOffset(offsetX.value.roundToInt(), 0) }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onHorizontalDrag = {
                        change, dragAmount ->
                        change.consume()
                        scope.launch {
                            offsetX.snapTo(offsetX.value + dragAmount)
                        }
                    },
                    onDragEnd = {
                        scope.launch {
                            if (offsetX.value > 200) {
                                // Swipe Right
                                MediaPlayer.create(context, R.raw.caja).start()
                            } else if (offsetX.value < -200) {
                                // Swipe Left
                                MediaPlayer.create(context, R.raw.explosion).start()
                            }
                            offsetX.animateTo(
                                targetValue = 0f,
                                animationSpec = spring(
                                    dampingRatio = 0.5f,
                                    stiffness = 400f
                                )
                            )
                        }
                    }
                )
            },
        elevation = CardDefaults.cardElevation(defaultElevation = cardElevation, hoveredElevation = cardElevation, focusedElevation = cardElevation, pressedElevation = cardElevation),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            AsyncImage(
                model = tienda.foto,
                contentDescription = "Foto de la tienda",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .padding(8.dp)
            )

            Column(modifier = Modifier.padding(8.dp)) {
                Text(text = tienda.nombre, style = MaterialTheme.typography.titleMedium)
                Text(text = tienda.calle, style = MaterialTheme.typography.bodySmall)
                Text(text = tienda.productoPrincipal, style = MaterialTheme.typography.bodyMedium)
                if (tienda.oferta) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Oferta",
                            tint = Color.Yellow,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "OFERTA",
                            modifier = Modifier.padding(start = 4.dp),
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                AnimatedVisibility(visible = expanded) {
                    Text(
                        text = tienda.descripcion,
                        modifier = Modifier.padding(top = 8.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Button(onClick = { expanded = !expanded }, modifier = Modifier.padding(top = 8.dp)) {
                    Text(text = if (expanded) "Ver menos" else "Ver más")
                }
            }
        }
    }
}