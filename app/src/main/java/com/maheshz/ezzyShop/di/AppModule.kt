package com.maheshz.ezzyShop.di

import android.content.Context
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.maheshz.ezzyShop.repositories.CartRepository
import com.maheshz.ezzyShop.room.AppDataBase
import com.maheshz.ezzyShop.room.CartDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// This object sets up a hilt module that can provide Room, Firebase services
// throughout app as a singleton instances, making DI easy & centralized

@Module // Define hoe to provide certain dependency
@InstallIn(SingletonComponent::class) // dependency are available app-wide
object AppModule {

    // Provides tht Firebase FireStore instance
    @Provides
    @Singleton
    fun provideFireBaseFirestore(): FirebaseFirestore{
        return FirebaseFirestore.getInstance()
    }

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext appContext: Context): AppDataBase{
        return AppDataBase.getDatabase(appContext)
    }

    @Provides
    fun provideCartDao(appDataBase: AppDataBase) : CartDao{
        return appDataBase.cartDao()
    }

    @Provides
    fun provideCartRepository(cartDao: CartDao): CartRepository {
        return CartRepository(cartDao)
    }

    @Provides
    @Singleton
    fun provideFireBaseAuth(): FirebaseAuth = Firebase.auth




}