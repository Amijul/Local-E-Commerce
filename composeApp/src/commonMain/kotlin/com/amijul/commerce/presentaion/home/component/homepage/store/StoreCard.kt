package com.amijul.commerce.presentaion.home.component.homepage.store

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amijul.commerce.domain.home.Eta
import com.amijul.commerce.domain.home.Store
import kotlin.math.roundToInt

@Composable
fun StoreCard(
    modifier: Modifier = Modifier,
    store: Store,
    imageCorner: Dp = 16.dp,
    onClick: (Store) -> Unit,
    imageContent: ( @Composable Modifier.() -> Unit)? = null

){

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(1.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .clickable( onClick = { onClick(store) } ),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDF6F6))
    ) {

        Row(Modifier.fillMaxWidth()
            .padding(14.dp)
        ) {
            // first store info column
            Column(modifier.fillMaxHeight()
                .weight(1f)
                .padding(end = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){

                CategoryBadge(store.category)
                Text(
                    text = store.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // distance + ETA
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    val distance = store.distanceMeters?.let { formatDistance(it) } ?: "—"
                    InfoRow(
                        leading = "📍",
                        text = "$distance away"
                    )
                    InfoRow(
                        leading = "⭐",
                        text = formatRating(store.rating),
                        trailing = "  •  " + formatEta(store.eta)
                    )
                    // verified + scheduled
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Bullet("Verified")
                        Bullet(if (store.scheduleFree) "Free scheduled" else "Scheduled")
                    }
                    // express
                    store.expressFreeForm?.let { fee ->
                        InfoRow(leading = "⚡", text = "Express From ₹$fee")
                    }
                }
            }

            // second image column
            // RIGHT — hero image / placeholder
            Box(
                modifier = Modifier
                    .width(140.dp)
                    .fillMaxHeight()
                    //.size(width = 140.dp, height = 96.dp)
                    .clip(RoundedCornerShape(topStart = imageCorner, bottomEnd = imageCorner))
                    .background(Color(0xFFEAD9D9)),
                contentAlignment = Alignment.Center
            ) {
                if (imageContent != null) {
                    imageContent(Modifier.fillMaxSize())
                } else {
                    // Placeholder (replace by providing imageContent using your image loader)
                    Text("Image", color = Color(0xFF9D4243), fontWeight = FontWeight.SemiBold)
                }
            }
        }

    }
}



@Composable
private fun Bullet(text: String, color: Color = Color(0xFF6A6A6A)) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(Modifier.width(4.dp))
        Text(text, color = color, fontSize = 10.sp)
    }
}

@Composable
private fun InfoRow(
    leading: String? = null,
    icon: ImageVector? = null, // reserved (if you switch to icons later)
    text: String,
    trailing: String? = null,
    tint: Color = Color(0xFF6A6A6A)
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        when {
            leading != null -> Text(leading, color = tint, style = MaterialTheme.typography.bodySmall)
            icon != null -> Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(16.dp))
        }
        Spacer(Modifier.width(6.dp))
        Text(text, color = tint, style = MaterialTheme.typography.bodySmall)
        if (!trailing.isNullOrBlank()) {
            Text(trailing, color = tint, style = MaterialTheme.typography.bodySmall)
        }
    }
}

/* ----------------------- Formatting helpers (UI-only) ----------------------- */

private fun formatDistance(meters: Int): String {
    if (meters < 1000) return "${meters}m"
    val tenths = ((meters / 1000.0) * 10).roundToInt() // e.g., 1250m -> 12.5 -> 13 -> 1.3
    val oneDecimal = tenths / 10.0
    return "$oneDecimal km"
}
private fun formatEta(eta: Eta?): String =
    eta?.let { "ETA : ${it.minMinutes}-${it.maxMinutes} min" } ?: "ETA : —"
fun formatRating(rating: Double?): String =
    rating?.let { formatOneDecimal(it) } ?: "No rating"
fun formatOneDecimal(value: Double): String {
    val tenths = (value * 10).roundToInt()
    val oneDecimal = tenths / 10.0
    val intPart = oneDecimal.toInt()
    return if (oneDecimal == intPart.toDouble()) "${intPart}.0" else oneDecimal.toString()
}