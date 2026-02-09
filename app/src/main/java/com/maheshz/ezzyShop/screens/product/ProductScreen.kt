package com.maheshz.ezzyShop.screens.product

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.maheshz.ezzyShop.screens.navigation.Screens
import com.maheshz.ezzyShop.viewmodels.CartViewModel
import com.maheshz.ezzyShop.viewmodels.ProductViewModel

@Composable
fun ProductScreen(
    categoryId: String,
    navController: NavController,
    productViewModel: ProductViewModel = hiltViewModel(),
    cartViewMModel: CartViewModel = hiltViewModel()
){
    // Fetch products from the viewModel
    LaunchedEffect(categoryId){
        productViewModel.fetchProducts(categoryId)
    }
    // Collect the products from the viewModel
    val productState = productViewModel.products.collectAsState()
    val products = productState.value
    val context = LocalContext.current

    // Display the Product
    Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {

        // If there is no product
        if (products.isEmpty()) {
            Text(
                text = "No Products Found",
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(products) { product ->
                    ProductItem(
                        product = product,
                        onclick = {
                            // Navigate to ProductDetailsScreen with the product ID
                            navController.navigate(Screens.ProductDetails.createRoute(product.id))
                        },
                        onAddToCart = {
                            // Add the product to cart "Room DataBase"
                            cartViewMModel.addToCart(product)
                            Log.v("TAGY", "Product added to cart")

                            // Show the Toast message here
                            android.widget.Toast.makeText(
                                context,
                                "'${product.name}' added to cart",
                                android.widget.Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }
            }
        }
    }
}