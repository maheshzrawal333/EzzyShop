package com.maheshz.ezzyShop.screens.home

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.maheshz.ezzyShop.screens.navigation.Screens
import com.maheshz.ezzyShop.viewmodels.CartViewModel

@Composable
fun BottomNavigationBar(
    navController: NavController,
    cartViewModel: CartViewModel = hiltViewModel()
){

    val cartItems by cartViewModel.cartItem.collectAsState(initial = emptyList())
    val currentBadgeCount = cartItems.size

    val items = listOf(
        BottomNavItems(
            title = "Home",
            icon = Icons.Default.Home,
            route = Screens.Home.route
        ),
        BottomNavItems(
            title = "Categories",
            icon = Icons.Default.Search,
            route = Screens.CategoryList.route
        ),
        BottomNavItems(
            title = "WishList",
            icon = Icons.Default.Favorite,
            route = Screens.Cart.route,
            badgeCount = 0
        ),
        BottomNavItems(
            title = "Cart",
            icon = Icons.Default.ShoppingCart,
            route = Screens.Cart.route,
            badgeCount = currentBadgeCount
        ),
        BottomNavItems(
            title = "Profile",
            icon = Icons.Default.Person,
            route = Screens.Profile.route
        )
    )

    // Converting the current nav back stack entry into a state
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    // Getting the route of the current destination
    val currentRoute = navBackStackEntry?.destination?.route


    NavigationBar(
        modifier = Modifier.height(82.dp),
        containerColor = Color.White,
        contentColor = Color.Black,
        tonalElevation = 8.dp
    ) {
        items.forEach { item ->
            NavigationBarItem(
                icon = {
                    // Icons with Badge
                    if (item.badgeCount >0){
                        BadgedBox(badge = {Badge{Text(item.badgeCount.toString())}}) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                modifier = Modifier.size(24.dp))
                        }
                    }
                    // Icons with No Badge
                    else{
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                },
                label = {Text(item.title)},
                selected = currentRoute == item.route,
                onClick = {
                    // Navigating to the screens
                    navController.navigate(item.route){
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                }
            )
        }
    }

}

data class BottomNavItems(
    val title: String,
    val icon: ImageVector,
    val route: String,
    val badgeCount: Int = 0
)