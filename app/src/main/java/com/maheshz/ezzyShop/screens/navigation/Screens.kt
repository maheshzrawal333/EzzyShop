package com.maheshz.ezzyShop.screens.navigation

sealed class Screens(val route: String){
    // Define screen routes for navigation in Compose
    // Each object represents a screen in the app's nav graph
    object Cart: Screens("Cart")

    object ProductDetails: Screens("product_details/{productId}") {
        fun createRoute(productId: String) = "product_details/$productId"
    }

    object ProductList: Screens("product_list/{categoryId}"){
        fun createRoute(categoryId: String) = "product_list/$categoryId"
    }

    object CategoryList: Screens("category_list")

    object Profile: Screens("Profile")
    object Login: Screens("Login")
    object SignUp: Screens("SignUp")

    object Home: Screens("Home")
}