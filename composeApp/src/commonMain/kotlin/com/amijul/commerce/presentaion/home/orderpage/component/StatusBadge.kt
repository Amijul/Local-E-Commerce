package com.amijul.commerce.presentaion.home.orderpage.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FireTruck
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.amijul.commerce.domain.home.OrderStatus

@Composable
fun StatusBadge(status: OrderStatus) {
    val (bg, fg, label) = when (status) {
        OrderStatus.OUT_FOR_DELIVERY -> Triple(Color(0xFFDFF7E7), Color(0xFF12824C), "Out for delivery")
        OrderStatus.PREPARING        -> Triple(Color(0xFFFFF3CD), Color(0xFF9A6B00), "Preparing your order")
        OrderStatus.DELIVERED        -> Triple(Color(0xFFE7F0FF), Color(0xFF1E5FB3), "Delivered")
        OrderStatus.CANCELLED        -> Triple(Color(0xFFFFE9E9), Color(0xFFB3261E), "Cancelled")
    }
    Row(modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.FireTruck,
            contentDescription = " Truck",
            tint = Color(0xFF378895),
            modifier = Modifier.size(18.dp)
        )

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .background(bg)
                .padding(horizontal = 10.dp, vertical = 6.dp)
        ) { Text(label, color = fg, style = MaterialTheme.typography.labelMedium) }
    }

}