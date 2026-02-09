package com.maheshz.ezzyShop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.maheshz.ezzyShop.screens.home.HomeScreen
import androidx.navigation.compose.composable
import com.maheshz.ezzyShop.screens.cart.CartScreen
import com.maheshz.ezzyShop.screens.categories.CategoryScreen
import com.maheshz.ezzyShop.screens.navigation.Screens
import com.maheshz.ezzyShop.screens.product.ProductScreen
import com.maheshz.ezzyShop.screens.product.ProductDetailScreen
import com.maheshz.ezzyShop.screens.profile.LoginScreen
import com.maheshz.ezzyShop.screens.profile.ProfileScreen
import com.maheshz.ezzyShop.screens.profile.SignUpScreen
import com.maheshz.ezzyShop.viewmodels.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.activity.enableEdgeToEdge

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
                // Navigation System
                val navController = rememberNavController()

                // AuthView Model
                val authViewModel: AuthViewModel = hiltViewModel()

                // properly observe the state
                val isLoggedIn by remember {
                    derivedStateOf {
                        authViewModel.isLoggedIn
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = "Home",
                ) {
                    // Define routes using composable(){}
                    // for each screen you want to support
                    composable(Screens.Home.route) {
                        HomeScreen(
                            navController = navController,
                            onProfileClick = { navController.navigate(Screens.Profile.route) },
                            onCartClick = { navController.navigate(Screens.Cart.route) })
                    }

                    composable(Screens.Cart.route) {
                        CartScreen(navController = navController)
                    }

                    composable(Screens.Profile.route) {
                        ProfileScreen(
                            navController = navController,
                            onSignOut = {
                                authViewModel.signOut()
                                navController.navigate(Screens.Login.route)
                            })
                    }
                    composable(Screens.CategoryList.route) {
                        CategoryScreen(
                            navController = navController,
                            onCategoryClick = {},
                            onCartClick = { navController.navigate(Screens.Cart.route) },
                            onProfileClick = {
                                // Switch for logging in or display profile
                                if (isLoggedIn) {
                                    navController.navigate(Screens.Profile.route)
                                } else {
                                    navController.navigate(Screens.Login.route)
                                }
                            }
                        )
                    }

                    composable(Screens.ProductDetails.route) {
                        val productId = it.arguments?.getString("productId")
                        if (productId != null) {
                            ProductDetailScreen(
                                productId = productId
                            )
                        }
                    }

                    composable(Screens.ProductList.route) {
                        val categoryId = it.arguments?.getString("categoryId")
                        if (categoryId != null) {
                            ProductScreen(
                                categoryId = categoryId,
                                navController = navController
                            )
                        }
                    }

                    composable(Screens.SignUp.route) {
                        SignUpScreen(
                            onNavigateToLogin = {
                                navController.navigate(Screens.Login.route)
                            },
                            onSignUpSuccess = {
                                navController.navigate(Screens.Login.route)
                            }
                        )
                    }

                    composable(Screens.Login.route) {
                        LoginScreen(
                            onNavigateToSignUp = {
                                navController.navigate(Screens.SignUp.route)
                            },
                            onLoginSuccess = {
                                navController.navigate(Screens.Home.route)
                            }
                        )
                    }
                }
        }
    }
}



