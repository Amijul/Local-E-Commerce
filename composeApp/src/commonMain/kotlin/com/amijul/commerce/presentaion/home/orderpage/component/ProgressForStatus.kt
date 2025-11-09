package com.amijul.commerce.presentaion.home.orderpage.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.amijul.commerce.domain.home.OrderStatus

@Composable
fun ProgressForStatus(status: OrderStatus) {
    val progress = when (status) {
        OrderStatus.PREPARING -> 0.35f
        OrderStatus.OUT_FOR_DELIVERY -> 0.75f
        OrderStatus.DELIVERED -> 1f
        OrderStatus.CANCELLED -> 0f
    }
    LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(RoundedCornerShape(3.dp)),
        trackColor = MaterialTheme.colorScheme.surfaceVariant,
        color = MaterialTheme.colorScheme.primary
    )
}