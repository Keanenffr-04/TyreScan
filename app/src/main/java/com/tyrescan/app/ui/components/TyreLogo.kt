package com.tyrescan.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.tyrescan.app.ui.theme.AccentOrange
import com.tyrescan.app.ui.theme.TextWhite

/** A simple tyre symbol drawn in code, so no image files are needed. */
@Composable
fun TyreLogo(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .size(120.dp)
            .semantics { contentDescription = "TyreScan logo" },
    ) {
        drawCircle(
            color = TextWhite,
            radius = size.minDimension / 2f - 8.dp.toPx(),
            center = center,
            style = Stroke(width = 22.dp.toPx()),
        )
        drawCircle(
            color = AccentOrange,
            radius = size.minDimension / 6f,
            center = center,
        )
    }
}
