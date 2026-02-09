package com.maheshz.ezzyShop.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.maheshz.ezzyShop.model.Product
import kotlinx.coroutines.flow.Flow

// DAO: for handling operations related to a cart table/entity, adding
// items to cart, retrieving cart contents, deleting items.
@Dao
interface CartDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCardItem(cartItem: Product)

    @Update
    suspend fun updateCartItem(cartItem: Product)

    @Delete
    suspend fun deleteCartItem(cartItem: Product)

    @Query("SELECT * FROM cart_items")
    fun getAllCartItems(): Flow<List<Product>>

    @Query("SELECT * FROM cart_items WHERE id= :productId")
    suspend fun getCartItemById(productId: String): Product?

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()
}