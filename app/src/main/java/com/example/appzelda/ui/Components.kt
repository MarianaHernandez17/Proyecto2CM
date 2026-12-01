package com.example.appzelda.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.appzelda.R

/** Trifuerza dibujada con Canvas (sin imágenes). */
@Composable
fun TriforceIcon(
    modifier: Modifier = Modifier,
    width: Dp = 56.dp,
    color: Color = Color(0xFFC9A227)
) {
    Canvas(modifier = modifier.size(width = width, height = width * 0.866f)) {
        val w = size.width
        val h = size.height
        fun triangle(x1: Float, y1: Float, x2: Float, y2: Float, x3: Float, y3: Float) {
            val path = Path().apply {
                moveTo(x1 * w, y1 * h)
                lineTo(x2 * w, y2 * h)
                lineTo(x3 * w, y3 * h)
                close()
            }
            drawPath(path, color)
        }
        triangle(0.5f, 0f, 0.75f, 0.5f, 0.25f, 0.5f)   // arriba
        triangle(0.25f, 0.5f, 0.5f, 1f, 0f, 1f)        // abajo izquierda
        triangle(0.75f, 0.5f, 1f, 1f, 0.5f, 1f)        // abajo derecha
    }
}

/** Barra superior verde con título dorado y línea dorada inferior. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZeldaTopBar(title: String, onBack: (() -> Unit)? = null) {
    Column {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = title,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            },
            navigationIcon = {
                if (onBack != null) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back))
                    }
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,
                titleContentColor = MaterialTheme.colorScheme.secondary,
                navigationIconContentColor = MaterialTheme.colorScheme.secondary
            )
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.secondary, thickness = 2.dp)
    }
}