package com.amijul.commerce.presentaion.home.component.homepage.store

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.amijul.commerce.domain.home.StoreCategory

@Composable
fun CategoryBadge(category: StoreCategory) {

    val (bg, fg, label) = when (category) {
        StoreCategory.CLOTHING     -> Triple(Color(0xFFE8ECFF), Color(0xFF4A5DD6), "Clothing")
        StoreCategory.PHARMACY     -> Triple(Color(0xFFE9FFE8), Color(0xFF2E9E45), "Pharmacy")
        StoreCategory.BAKERY       -> Triple(Color(0xFFFFE8F1), Color(0xFFB24A75), "Bakery")
        StoreCategory.GROCERY      -> Triple(Color(0xFFE9FFF7), Color(0xFF1E9E86), "Grocery")
        StoreCategory.ELECTRONICS  -> Triple(Color(0xFFE8FBFF), Color(0xFF2E7EA6), "Electronics")
        StoreCategory.OTHER        -> Triple(Color(0xFFF0F0F0), Color(0xFF666666), "Other")
    }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(40))
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(text = label, color = fg, style = MaterialTheme.typography.labelMedium)
    }
}