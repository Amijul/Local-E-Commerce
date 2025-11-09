package com.amijul.commerce.presentaion.home.component.homepage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InfoChip(
    text: String,
    onClick: () -> Unit = {},
    container: Color = Color.White,
    accent: Color = Color(0xFF9D4243),
    icon: ImageVector = Icons.Outlined.AccessTime,
    modifier: Modifier = Modifier,
    iconColor: Color = Color(0xFFFFFFFF)
) {
    AssistChip(
        onClick = onClick,
        shape = CircleShape,
        colors = AssistChipDefaults.assistChipColors(
            containerColor = container,
            labelColor = accent
        ),
        leadingIcon = {
            Box(
                modifier = Modifier
                    .background(accent, CircleShape)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = iconColor, modifier = modifier.size(14.dp))
            }
        },
        label = { Text(text, style = MaterialTheme.typography.labelLarge, fontSize = 10.sp, maxLines = 1) },
        modifier = modifier
            .padding(0.dp)                    // outer spacing handled by parent
            .defaultMinSize(minHeight = 40.dp) // keep a nice minimum height
            .wrapContentWidth()                // <-- key: size to content
    )
}

