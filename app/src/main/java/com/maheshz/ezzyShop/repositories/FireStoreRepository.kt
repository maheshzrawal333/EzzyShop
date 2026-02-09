package com.maheshz.ezzyShop.repositories

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.maheshz.ezzyShop.model.Category
import com.maheshz.ezzyShop.model.Product
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import okhttp3.internal.wait
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FireStoreRepository @Inject constructor( private val firestore: FirebaseFirestore) {

    // Flow: Is a cold stream of asynchronous data in kotlin -- It only starts running when
    // collected (like "Live Data")

    // CallBackFlow: lets you turn callback-based code into a Flow
    fun getCategoriesFlow(): Flow<List<Category>> = callbackFlow {
        val listenerRegistration = firestore
            .collection("categories")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    println("Error fetching categories: ${error.message}")
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val categories = snapshot.toObjects(Category::class.java)
                    trySend(categories)
                }
            }
        // Close the Flow when the listener is no longer needed
        awaitClose {
            listenerRegistration.remove()
        }
    }

    suspend fun getProductsByCategory(categoryId: String): List<Product>{
        // Result will contain a QuerySnapshot of all documents in "products" where
        // "categoryId" matches the provided value
        return try {
            val result = firestore.collection("products")
                .whereEqualTo("categoryId", categoryId)
                .get()
                .await()
            result.toObjects(Product::class.java).also {
                Log.v("TAGY","Mapped Products: $it")
            }
        }catch (e: Exception){
            emptyList()
        }
    }

    suspend fun getProductById(productId: String): Product?{
        return try {
            val result = firestore.collection("products")
                .document(productId)
                .get()
                .await()

            result.toObject(Product::class.java)
        }catch (e: Exception){
            null
        }
    }

    suspend fun getAllProductsInFirestore(): List<Product>{
        // Get all products and filter locally (for small DataBase)
        return try {
            val allProduct = firestore.collection("products")
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Product::class.java) }

            allProduct
        }catch (e: Exception){
            emptyList()
        }
    }

    suspend fun searchProduct(query: String): List<Product> {
        return try {
            // Convert Query to lowercase for case-insensitive search
            val searchQuery = query.lowercase()

            // Get all products and filter locally
            val allProducts = firestore.collection("products")
                .get()
                .await()
                .documents
                .mapNotNull { it.toObject(Product::class.java) }

            // Filter products where name contains the query
            allProducts.filter { product ->
                product.name.lowercase().contains(searchQuery)
            }
        }catch (e: Exception){
            Log.e("TAGY", "Error searching products: ${e.message}")
            emptyList()
        }
    }

}