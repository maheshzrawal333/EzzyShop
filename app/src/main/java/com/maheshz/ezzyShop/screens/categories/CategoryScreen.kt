package com.maheshz.ezzyShop.screens.categories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.wear.compose.material.Text
import com.maheshz.ezzyShop.model.Category
import com.maheshz.ezzyShop.screens.navigation.Screens
import com.maheshz.ezzyShop.viewmodels.CategoryViewModel

@Composable
fun CategoryScreen(
    navController: NavController,
    onCategoryClick: () -> Unit,
    categoryViewModel: CategoryViewModel = hiltViewModel(),
    onCartClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
){
    val categoriesState = categoryViewModel.categories.collectAsState()
    val categories = categoriesState.value

    Column {
        if (categories.isEmpty()){
            Box(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(top = 16.dp),
                contentAlignment = Alignment.Center) {
                Text(
                    text = "No Categories Found",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }else{
            // Categories Title
            Text(
                text = "Categories",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                )
            )
            // Categories Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
            ) {
                items(categories){ category ->
                    CategoryItem(
                        category = category,
                        onClick = {
                            navController.navigate(
                                Screens.ProductList.createRoute(category.id.toString())
                            )
                         }
                    )
                }
            }
        }
    }
}