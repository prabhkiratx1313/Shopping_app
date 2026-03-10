package com.example.shoppingapp.presentation.screens


import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.presentation.TopBarComponent
import com.example.shoppingapp.presentation.components.HorizontalCarousel
import com.example.shoppingapp.presentation.components.SearchBarComponentForHomeScreen
import com.example.shoppingapp.presentation.navigation.Routes
import com.example.shoppingapp.presentation.viewModels.ShoppingAppViewModel

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun HomeScreenUi(
//    navController: NavController,
//    viewModel: ShoppingAppViewModel = hiltViewModel()
//) {
//
//    val homeState by viewModel.homeScreenState.collectAsStateWithLifecycle()
//
//    LaunchedEffect(Unit) {
//        viewModel.getAllSuggestedProducts()
//    }
//
//    val scrollBehavior =
//        TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
//
//    Scaffold(
//        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
//
//        topBar = {
//            TopAppBar(
//                title = { Text("Shopping App", fontWeight = FontWeight.Bold) },
//                scrollBehavior = scrollBehavior
//            )
//        }
//
//    ) { innerPadding ->
//
//        when {
//            homeState.isLoading -> {
//                Box(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(innerPadding),
//                    contentAlignment = Alignment.Center
//                ) {
//                    CircularProgressIndicator()
//                }
//            }
//
//            homeState.errorMessage != null -> {
//                Box(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(innerPadding),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text(homeState.errorMessage!!)
//                }
//            }
//
//            else -> {
//
//                LazyColumn(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(innerPadding)
//                ) {
//
//                    // 🔎 Search Bar
//                    item {
//                        OutlinedTextField(
//                            value = "",
//                            onValueChange = {},
//                            placeholder = { Text("Search products...") },
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .padding(16.dp)
//                        )
//                    }
//
//                    // 🟢 Categories Section
//                    item {
//
//                        Row(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .padding(horizontal = 16.dp),
//                            horizontalArrangement = Arrangement.SpaceBetween
//                        ) {
//                            Text(
//                                text = "Categories",
//                                fontWeight = FontWeight.Bold,
//                                fontSize = 18.sp
//                            )
//
//                            Text(
//                                text = "View All",
//                                color = MaterialTheme.colorScheme.primary,
//                                modifier = Modifier.clickable {
//                                    navController.navigate(Routes.CategoryScreen)
//                                }
//                            )
//                        }
//                    }
//
//                    item {
//                        LazyRow(
//                            contentPadding = PaddingValues(16.dp),
//                            horizontalArrangement = Arrangement.spacedBy(12.dp)
//                        ) {
//                            items(homeState.categories ?: emptyList()) { category ->
//                                CategoryItem(
//                                    imageUrl = category.categoryImage,
//                                    name = category.name,
//                                    onClick = {
//                                        navController.navigate(
//                                            Routes.EachCategoryItemsScreen(
//                                                categoryName = category.name
//                                            )
//                                        )
//                                    }
//                                )
//                            }
//                        }
//                    }
//
//                    // 🔥 Flash Sale Header
//                    item {
//
//                        Row(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .padding(horizontal = 16.dp, vertical = 8.dp),
//                            horizontalArrangement = Arrangement.SpaceBetween
//                        ) {
//                            Text(
//                                text = "Flash Sale",
//                                fontWeight = FontWeight.Bold,
//                                fontSize = 18.sp
//                            )
//
//                            Text(
//                                text = "See More",
//                                color = MaterialTheme.colorScheme.primary,
//                                modifier = Modifier.clickable {
//                                    navController.navigate(Routes.AllCategoriesScreen)
//                                }
//                            )
//                        }
//                    }
//
//                    // 🛍 Flash Sale Products
//                    item {
//                        LazyRow(
//                            contentPadding = PaddingValues(horizontal = 16.dp),
//                            horizontalArrangement = Arrangement.spacedBy(12.dp)
//                        ) {
//                            items(homeState.products ?: emptyList()) { product ->
//                                ProductCard(
//                                    product = product,
//                                    navController = navController
//                                )
//                            }
//                        }
//                    }
//
//                    item { Spacer(modifier = Modifier.height(20.dp)) }
//                }
//            }
//        }
//    }
//}
//@Composable
//fun CategoryItem(
//    imageUrl: String,
//    name: String,
//    onClick: () -> Unit
//) {
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier
//            .clickable { onClick() }
//    ) {
//
//        AsyncImage(
//            model = imageUrl,
//            contentDescription = null,
//            contentScale = ContentScale.Crop,
//            modifier = Modifier
//                .size(70.dp)
//                .clip(CircleShape)
//        )
//
//        Spacer(modifier = Modifier.height(6.dp))
//
//        Text(name, fontSize = 12.sp)
//    }
//}

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.shoppingapp.R


data class LowPriceCardItem(
    val image: Int,
    val price: String,
    val cardName: String
)

data class DetailedProductItem(
    val image: Int,
    val productName: String,
    val productPrice: String,
    val discountedPrice: String,
    val discount: String,
    val rating: String,
    val ratingCount: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenUi(
    viewModel: ShoppingAppViewModel = hiltViewModel(),
    navController: NavController
) {
    val homeState by viewModel.homeScreenState.collectAsStateWithLifecycle()

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        snapAnimationSpec = spring(
            stiffness = Spring.StiffnessMedium,
        )
    )

    val listState = rememberLazyListState()

    var selectedIndex by remember { mutableIntStateOf(value = 0) }
    val options = listOf("Sort", "Category", "Gender", "Filters")

    // this is for the suggested for you column
    val getAllSuggestedProduct =
        viewModel.getAllSuggestedProductsState.collectAsStateWithLifecycle()
    val getSuggestedProductData: List<ProductDataModels> =
        getAllSuggestedProduct.value.userData.orEmpty().filterNotNull()

    LaunchedEffect(key1 = Unit) {
        viewModel.getAllSuggestedProducts()
    }

    if (homeState.isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    } else if (homeState.errorMessage != null) {
        Box(modifier = Modifier.fillMaxSize()) {
            Text(text = homeState.errorMessage!!)
        }
    } else {

        val items = listOf(
            LowPriceCardItem(
                image = 1,
                price = "\$299",
                cardName = "Kids Boys"
            ),
            LowPriceCardItem(
                image = 1,
                price = "\$299",
                cardName = "Kids Girls"
            ),
            LowPriceCardItem(
                image = 1,
                price = "\$299",
                cardName = "Kids Clothing"
            ),
            LowPriceCardItem(
                image = 1,
                price = "\$299",
                cardName = "Jewellery"
            ),
            LowPriceCardItem(
                image = 1,
                price = "\$299",
                cardName = "Women Sarees"
            )
        )

        val productItems = listOf(
            DetailedProductItem(
                image = R.drawable.boy,
                productName = "Kids Wear",
                productPrice = "289",
                discountedPrice = "248",
                discount = "20% Off",
                rating = "4.2",
                ratingCount = "(12,707)"
            ),
            DetailedProductItem(
                image = R.drawable.boy,
                productName = "Kids Wear",
                productPrice = "289",
                discountedPrice = "248",
                discount = "20% Off",
                rating = "4.2",
                ratingCount = "(12,707)"
            ),
            DetailedProductItem(
                image = R.drawable.boy,
                productName = "Kids Wear",
                productPrice = "289",
                discountedPrice = "248",
                discount = "20% Off",
                rating = "4.2",
                ratingCount = "(12,707)"
            ),
            DetailedProductItem(
                image = R.drawable.boy,
                productName = "Kids Wear",
                productPrice = "289",
                discountedPrice = "248",
                discount = "20% Off",
                rating = "4.2",
                ratingCount = "(12,707)"
            ),
            DetailedProductItem(
                image = R.drawable.boy,
                productName = "Kids Wear",
                productPrice = "289",
                discountedPrice = "248",
                discount = "20% Off",
                rating = "4.2",
                ratingCount = "(12,707)"
            ),
            DetailedProductItem(
                image = R.drawable.boy,
                productName = "Kids Wear",
                productPrice = "289",
                discountedPrice = "248",
                discount = "20% Off",
                rating = "4.2",
                ratingCount = "(12,707)"
            )
        )

        Scaffold(
            modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
            topBar = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    TopBarComponent(scrollBehavior, navController)
                    SearchBarComponentForHomeScreen(navController)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        ) { innerPadding ->

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .background(color = Color.White)
                    .padding(innerPadding)
            ) {
                item {
                    // Categories Section
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    ) {

                        // Add a "View All" item at the end
                        item {
                            ViewAllCategoryItem(
                                onClick = {
                                    navController.navigate(Routes.CategoryScreen)
                                }
                            )
                        }

                        items(
                            homeState.categories ?: emptyList()
                        ) { category ->
                            CategoryItem(
                                ImageUrl = category.categoryImage,
                                Category = category.name,
                                onClick = {
                                    navController.navigate(
                                        Routes.EachCategoryItemsScreen(
                                            categoryName = category.name
                                        )
                                    )
                                }
                            )
                        }
                    }
                }

                item {
                    HorizontalCarousel()

                    // Flash Sale Section
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Flash Sale",
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray,
                                fontSize = 20.sp
                            )

                            Text(
                                text = "See more",
                                color = colorResource(id = R.color.orange),
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.clickable {
                                    // Handle "See more" click
                                    navController.navigate(Routes.SeeAllProductsScreen)
                                }
                            )
                        }

                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(homeState.products ?: emptyList()) { product ->
                                ProductCard(
                                    product = product,
                                    navController = navController
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        Text(
                            text = "Low Price Store",
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}


// This is the All Category tab in Category Row
@Composable
fun ViewAllCategoryItem(
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(color = colorResource(R.color.grey)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.categories_icon),
                modifier = Modifier.padding(8.dp),
                contentDescription = "View All",
                tint = Color.Unspecified
            )
        }

        Text(text = "All", style = MaterialTheme.typography.bodyMedium)
    }
}


// This the category items in showing in Circle
@Composable
fun CategoryItem(
    ImageUrl: String,
    Category: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(horizontal = 8.dp)
            .clickable {
                onClick()
            }
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color.LightGray, CircleShape)
        ) {
            AsyncImage(
                model = ImageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
            )
        }
        Text(Category, style = MaterialTheme.typography.bodyMedium)
    }
}


// it is the Flash sell section Product Card
@Composable
fun ProductCard(product: ProductDataModels, navController: NavController) {
    Card(
        modifier = Modifier
            .width(150.dp)
            .clickable {
                navController.navigate(Routes.EachProductDetailsScreen(productId =  product.productId))
            }
            .aspectRatio(ratio = 0.7f),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            AsyncImage(
                model = product.image,
                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .width(
                        100.dp
                    )
                    .clip(RoundedCornerShape(8.dp))
                    .aspectRatio(ratio = 1f),

                contentScale = ContentScale.Crop,

                )
            Column(modifier = Modifier.padding(8.dp))
            {
                Text(
                    text = product.name,
                    maxLines = 1,

                    style = MaterialTheme.typography.bodyMedium,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "\$${product.finalPrice}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "\$${product.price}",
                )
            }
        }
    }
}
