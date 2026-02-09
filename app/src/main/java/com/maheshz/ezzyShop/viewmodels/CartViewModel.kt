package com.maheshz.ezzyShop.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maheshz.ezzyShop.model.Product
import com.maheshz.ezzyShop.repositories.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(private val repository: CartRepository): ViewModel() {

    val cartItem = repository.allCartItem

    fun addToCart(product: Product){
        viewModelScope.launch {
            repository.addToCart(product)
        }
    }

    fun removeFromCart(cartItem: Product){
        viewModelScope.launch {
            repository.removeCartItem(cartItem)
        }
    }

    fun clearCart() = viewModelScope.launch {
            repository.clearCart()
    }

    fun  calculateTotal(items: List<Product>): Double{
        return items.sumOf { it.price }
    }


}