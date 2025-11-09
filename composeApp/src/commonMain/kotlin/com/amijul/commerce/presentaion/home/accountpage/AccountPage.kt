package com.amijul.commerce.presentaion.home.accountpage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.amijul.commerce.domain.account.menuItems
import com.amijul.commerce.domain.account.userData
import com.amijul.commerce.presentaion.home.accountpage.component.LogoutBlock
import com.amijul.commerce.presentaion.home.accountpage.component.MenuCard
import com.amijul.commerce.presentaion.home.accountpage.component.ProfileHeader

@Composable
fun AccountPage(
    modifier: Modifier = Modifier,
) {

    Column(modifier = modifier.fillMaxSize()
        .background(Color(0xA3EAE5E5))
        .statusBarsPadding()
        .navigationBarsPadding()
        .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        ProfileHeader(user = userData())

        MenuCard(
            items = menuItems(),
            onItemClick = {},
        )

        LogoutBlock( onLogout = {} )

    }
}