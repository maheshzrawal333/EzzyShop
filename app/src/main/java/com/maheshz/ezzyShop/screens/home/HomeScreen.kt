package com.maheshz.ezzyShop.screens.home

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.maheshz.ezzyShop.screens.navigation.Screens
import com.maheshz.ezzyShop.viewmodels.CategoryViewModel
import com.maheshz.ezzyShop.viewmodels.ProductViewModel
import com.maheshz.ezzyShop.viewmodels.SearchViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(navController: NavController,
               onProfileClick: () -> Unit,
               onCartClick: () -> Unit,
               productViewModel: ProductViewModel = hiltViewModel(),
               categoryViewModel: CategoryViewModel = hiltViewModel(),
               searchViewModel: SearchViewModel = hiltViewModel()
){
    Scaffold(
        topBar = {MyTopAppBar(onProfileClick,onCartClick)},
        bottomBar = {BottomNavigationBar(navController)}
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Search Section
            val searchQuery = remember { mutableStateOf("") }
            val focusManager = LocalFocusManager.current

            MySearchBar(
                query = searchQuery.value,
                onQueryChange = {searchQuery.value = it},
                onSearch = {searchViewModel.searchProduct(searchQuery.value)
                           focusManager.clearFocus()},
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
            //Search Result Section
            if (searchQuery.value.isNotBlank()){
                SearchResultSection(
                    navController = navController,
                     // searchViewModel = searchViewModel // in case hiltViewModel not used
                )
            }

            // Categories Section
            SectionTitle("Categories","See All") {
                navController.navigate(Screens.CategoryList.route)
            }

            // Mock the category data
            val categoriesState = categoryViewModel.categories.collectAsState()
            val categories = categoriesState.value

            // The Selected Category
            val selectedCategory = remember { mutableStateOf(0) }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            )
            {
                items(categories.size) {
                    CategoryChip(
                        icon = categories[it].iconUrl,
                        text = categories[it].name,
                        isSelected = selectedCategory.value == it,
                        onClick = {
                            selectedCategory.value = categories[it].id

                           navController.navigate(
                               Screens.ProductList.createRoute(categories[it].id.toString())
                           )
                        }
                    )

                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Featured Products Section
            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("Featured","See All") {
                navController.navigate(
                    Screens.CategoryList.route
                )
            }

            // Fetch products when the screen is first displayed
            productViewModel.getAllProductsInFirestore()
            val allProductsState = productViewModel.allProduct.collectAsState()
            val allProductsFound = allProductsState.value


            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp))
            {
                items(allProductsFound){ product ->
                    FeatureProductCard(product)
                    {
                        //** Handle the click event here **//
                        navController.navigate(
                            Screens.ProductDetails.createRoute(product.id)
                        )
                    }
                }
            }
        }
    }
}

