package com.amijul.commerce.presentaion.home.component

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.amijul.commerce.domain.navigation.Route
import com.amijul.commerce.domain.navigation.RouteDesk

@Composable
fun BottomBar(
    items: List<RouteDesk>,
    current: Route,
    onNavigate: (Route) -> Unit
) {
    NavigationBar(modifier = Modifier.fillMaxWidth(),
        windowInsets = WindowInsets(0)
    ) {
        items.forEach { desk ->
            NavigationBarItem(
                selected = current::class == desk.route::class,
                onClick = { onNavigate(desk.route) },
                icon = { desk.icon?.let { Icon(it, contentDescription = desk.label) } },
                label = { Text(desk.label) }
            )
        }
    }
}