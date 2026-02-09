package com.maheshz.ezzyShop.screens.product

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.rememberAsyncImagePainter
import com.maheshz.ezzyShop.viewmodels.CartViewModel
import com.maheshz.ezzyShop.viewmodels.ProductDetailsViewModel


@Composable
fun ProductDetailScreen(
    productId: String,
    productViewModel: ProductDetailsViewModel = hiltViewModel(),
    cartViewModel: CartViewModel = hiltViewModel()
){

    val context = LocalContext.current

    // Fetch the product details when the screen is first displayed
    LaunchedEffect(productId) {
        productViewModel.fetchProductDetails(productId)
    }

   // Collect the product details from the viewModel
    val productState = productViewModel.product.collectAsState()
    val product =productState.value

    if (product == null){
        Text(text = "Product not found")
    }else{
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp)) {
            // Product Image
            Box(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = rememberAsyncImagePainter(
                        model = product.imageUrl
                    ),
                    contentScale = ContentScale.Fit,
                    contentDescription = "Product Image",
                    modifier = Modifier.fillMaxWidth()
                        .height(300.dp)
                        .clip(
                            RoundedCornerShape(12.dp)
                        )
                )

                IconButton(
                    onClick = {
                        cartViewModel.addToCart(product)
                        // Show Toast Message
                        Toast.makeText(
                            context,
                            "'${product.name}' added to cart",
                            Toast.LENGTH_SHORT
                        ).show() },
                    modifier = Modifier.padding(16.dp).align(alignment = Alignment.TopEnd)
                        .background(color = MaterialTheme.colorScheme.primary),
                    shape = CircleShape,
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Add to Cart",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Product Name:
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Product Price
            Text(
                text = "$${product.price}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

        }

    }
}