package com.maheshz.ezzyShop.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.firebase.firestore.DocumentId

@Entity(tableName = "cart_items")
data class Product(

    @PrimaryKey
    val id: String = "",

    val name: String = "",

    val price: Double = 0.0,

    val imageUrl: String = "",

    val categoryId: String = ""
)
