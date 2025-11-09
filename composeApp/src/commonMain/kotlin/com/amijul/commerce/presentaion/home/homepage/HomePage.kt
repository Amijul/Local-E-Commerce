package com.amijul.commerce.presentaion.home.homepage

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.AddLocation
import androidx.compose.material.icons.outlined.FilterAlt
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.amijul.commerce.domain.home.sampleStores
import com.amijul.commerce.presentaion.home.component.homepage.InfoChip
import com.amijul.commerce.presentaion.home.component.homepage.store.HomeStoreList
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun HomePage(modifier: Modifier = Modifier) {

    BoxWithConstraints(modifier.fillMaxSize()) {

        Column(modifier.fillMaxSize()
            .padding(bottom = 10.dp)
            .statusBarsPadding()
            .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // For Location
            Row(modifier.fillMaxWidth()
                .padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    imageVector = Icons.Outlined.AddLocation,
                    contentDescription = "Location",
                    tint = Color(0xFF9D4243),
                    modifier = modifier.size(24.dp)
                )

                Text("Kolkata, kaikhali")
            }
            //Spacer(Modifier.height(16.dp))

            Row(modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Icon(
                    imageVector = Icons.Outlined.Tune,
                    contentDescription = "Tune",
                    tint = Color(0xFF9D4243),
                    modifier = modifier.size(28.dp)
                        .clickable( onClick = { })
                )

                OutlinedTextField(
                    value = "query",
                    onValueChange = {  },
                    placeholder = { Text("Search for shops or items") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.White) },
                    singleLine = true,
                    shape = RoundedCornerShape(25),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.White.copy(0.7f),
                        unfocusedBorderColor = Color.White.copy(0.7f),
                        cursorColor = MaterialTheme.colorScheme.primary,
                        focusedTextColor = MaterialTheme.colorScheme.onSurface,
                        unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                        focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                        unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        focusedContainerColor = Color.White.copy(0.4f),
                        unfocusedContainerColor = Color.White.copy(0.4f),
                        disabledContainerColor = Color.Transparent
                    ),
                    textStyle = MaterialTheme.typography.bodyMedium
                )

                Icon(
                    imageVector = Icons.Outlined.FilterAlt,
                    contentDescription = "Filter",
                    tint = Color(0xFF9D4243),
                    modifier = modifier.size(28.dp)
                        .clickable( onClick = { })
                )
            }
            // scheduling cards
            Row(modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoChip(
                    text = "open now",
                    onClick = { },
                    container = Color(0xFF9D4243),
                    accent = Color(0xFFFFFFFF),
                    icon = Icons.Outlined.AccessTime,
                    modifier = Modifier.weight(1f),
                    iconColor = Color(0xFF000000)
                )

                InfoChip(
                    text = "Express",
                    onClick = { },
                    container = Color(0xFFFFFFFF),
                    accent = Color(0xFF9D4243),
                    icon = Icons.Outlined.ShoppingCart,
                    modifier = Modifier.weight(1f)
                )

                InfoChip(
                    text = "Scheduled",
                    onClick = { },
                    container = Color(0xFFFFFFFF),
                    accent = Color(0xFF9D4243),
                    icon = Icons.Outlined.Schedule,
                    modifier = Modifier.weight(1f)
                )
            }

            HomeStoreList(
                stores = sampleStores(),
                onStoreClick = { store -> }
            )
            Spacer(Modifier.height(16.dp))

        }
    }
}