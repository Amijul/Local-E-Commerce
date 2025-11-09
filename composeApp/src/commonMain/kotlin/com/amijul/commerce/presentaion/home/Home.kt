package com.amijul.commerce.presentaion.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.amijul.commerce.domain.navigation.Route
import com.amijul.commerce.domain.navigation.bottomNavItems
import com.amijul.commerce.presentaion.home.accountpage.AccountPage
import com.amijul.commerce.presentaion.home.component.BottomBar
import com.amijul.commerce.presentaion.home.homepage.HomePage
import com.amijul.commerce.presentaion.home.orderpage.OrdersPage


@Composable
fun Home(
    start: Route = Route.Home,
    navState: MutableState<Route> = remember { mutableStateOf(start) }
) {


        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                BottomBar(
                    items = bottomNavItems,
                    current = navState.value,
                    onNavigate = { navState.value = it }
                )
            }
        ) {
            when(val screen = navState.value){
                Route.Home -> HomePage(Modifier.background(Color(0xFFFFBFC0)))
                Route.Order -> OrdersPage(modifier = Modifier)
                Route.Account -> AccountPage(Modifier)
            }
        }


}