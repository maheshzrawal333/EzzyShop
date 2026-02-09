package com.maheshz.ezzyShop.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maheshz.ezzyShop.model.Category
import com.maheshz.ezzyShop.repositories.FireStoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(private val repository: FireStoreRepository): ViewModel() {

    // Encapsulation: mutable internally, read-only externally
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> get()  = _categories

    init {
        fetchCategories()
    }

    private fun fetchCategories(){
        viewModelScope.launch {
            repository.getCategoriesFlow().catch {
                // Handle any errors
                println("Error in Flow")
            }
                .collect {
                    // Each time new data is emitted, this block runs
                    categories ->
                    // Update the stateflow with a new data
                    _categories.value = categories
                    println("Categories Updated in a ViewModel")
                }
        }
    }

}