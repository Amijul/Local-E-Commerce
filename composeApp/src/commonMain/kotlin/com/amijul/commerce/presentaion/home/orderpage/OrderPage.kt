package com.amijul.commerce.presentaion.home.orderpage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.amijul.commerce.data.home.order.sampleOrdersActive
import com.amijul.commerce.data.home.order.sampleOrdersPast
import com.amijul.commerce.domain.home.OrderSummary

@Composable
fun OrdersPage(
    modifier: Modifier = Modifier,
    activeOrders: List<OrderSummary> = sampleOrdersActive(),
    pastOrders: List<OrderSummary> = sampleOrdersPast(),
    onTrackOrder: (OrderSummary) -> Unit = {}
) {
    var tab by remember { mutableStateOf(0) } // 0 = Active, 1 = Past

    Surface(modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            // Title
            Text(
                "My Orders",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold)
            )
            Spacer(Modifier.height(8.dp))

            // Tabs
            val tabs = listOf(
                "Active Orders (${activeOrders.size})",
                "Past Orders (${pastOrders.size})"
            )
            SecondaryTabRow(selectedTabIndex = tab, containerColor = Color.Transparent) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = tab == index,
                        onClick = { tab = index },
                        text = { Text(title) }
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // List
            val orders = if (tab == 0) activeOrders else pastOrders
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(orders.size) { i ->
                    OrderCard(summary = orders[i], onTrack = onTrackOrder)
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}