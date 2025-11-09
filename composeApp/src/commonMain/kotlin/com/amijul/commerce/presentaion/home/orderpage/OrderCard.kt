package com.amijul.commerce.presentaion.home.orderpage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.amijul.commerce.domain.home.OrderStatus
import com.amijul.commerce.domain.home.OrderSummary
import com.amijul.commerce.presentaion.home.orderpage.component.ProgressForStatus
import com.amijul.commerce.presentaion.home.orderpage.component.StatusBadge

@Composable
fun OrderCard(
    summary: OrderSummary,
    onTrack: (OrderSummary) -> Unit
) {

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ){

            StatusBadge(summary.status)
            // Status row + store + order #
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(summary.storeName, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                Text("Order ${summary.orderNo}", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            ProgressForStatus(summary.status)

            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                // Ordered / ETA line + progress
                Text(
                    text = "Ordered at ${summary.orderedAt}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )

                // Ordered / ETA line + progress
                Text(
                    text = "Est. ${summary.eta}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            // Driver line (optional)
            summary.driverLine?.let {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0x402BE8CC))
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🚚", modifier = Modifier.padding(end = 8.dp))
                    Text(
                        it,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF378895)
                    )
                    Spacer(Modifier.weight(1f))
                    // small call button placeholder
                    Text("📞", modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.Transparent)
                        .padding(2.dp))
                }
            }

            // Items
            summary.items.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(item.emoji)
                    Spacer(Modifier.width(8.dp))
                    Column(Modifier.weight(1f)) {
                        Text(item.name, style = MaterialTheme.typography.bodyMedium)
                        Text(item.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text("₹${item.priceInr}", style = MaterialTheme.typography.bodyMedium)
                }
            }

            HorizontalDivider()

            // Total + action
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Total (${summary.items.size} items)", modifier = Modifier.weight(1f))
                Text("₹${summary.totalInr}", fontWeight = FontWeight.SemiBold)
            }

            if (summary.status == OrderStatus.OUT_FOR_DELIVERY || summary.status == OrderStatus.PREPARING) {
                Button(
                    onClick = { onTrack(summary) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("Track Order")
                }
            }

            Spacer(Modifier.height(30.dp))
        }
    }
}