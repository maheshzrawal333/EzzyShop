package com.maheshz.ezzyShop.repositories

import android.util.Log
import android.widget.Toast
import com.maheshz.ezzyShop.model.Product
import com.maheshz.ezzyShop.room.CartDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Acts as a bridge between ViewModel and Room DB
class CartRepository @Inject constructor(private val cartDao: CartDao) {

    val allCartItem: Flow<List<Product>> = cartDao.getAllCartItems()

    suspend fun addToCart(product: Product){
        val existingItem = cartDao.getCartItemById(product.id)

        if (existingItem != null){
            cartDao.updateCartItem(product)
            Log.v("TAGY", "Product already exists in cart")
        }else{
            cartDao.insertCardItem(product)
            Log.v("TAGY", "Product added to cart")
        }
    }

    suspend fun removeCartItem(product: Product){
        cartDao.deleteCartItem(product)
        Log.v("TAGY", "Product deleted from cart")
    }

    suspend fun clearCart(){
        cartDao.clearCart()
        Log.v("TAGY", "Cart cleared")
    }

}