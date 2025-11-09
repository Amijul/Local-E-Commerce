package com.amijul.commerce.presentaion.home.component.homepage.store

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.amijul.commerce.domain.home.Store

@Composable
fun HomeStoreList(
    stores: List<Store>,
    onStoreClick: (Store) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyColumn (
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 12.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)

    ){
        items( stores, key = {it.id.value}) { store ->
            StoreCard(
                store = store,
                onClick = { onStoreClick(store)}
            )
        }

    }
}