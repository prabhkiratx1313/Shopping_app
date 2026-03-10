package com.example.shoppingapp.presentation.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.R
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

// -------------------- DATA MODELS --------------------

data class Category(
    val name: String,
    val iconRes: Int
)

data class CategoryProductItem(
    val imageRes: Int,
    val categoryProductName: String,
    val categoryName: String
)

data class CategorySection(
    val category: Category,
    val products: List<CategoryProductItem>
)


// -------------------- MAIN SCREEN --------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(navController: NavController) {

    val categories = listOf(
        Category("Popular", com.example.shoppingapp.R.drawable.women_image),
        Category("Men", com.example.shoppingapp.R.drawable.women_image),
        Category("Women", com.example.shoppingapp.R.drawable.women_image),
        Category("Kids",com.example.shoppingapp.R.drawable.women_image)
    )

    val allProducts = listOf(
        CategoryProductItem(com.example.shoppingapp.R.drawable.boy, "T-Shirt", "Men"),
        CategoryProductItem(com.example.shoppingapp.R.drawable.boy, "Jeans", "Men"),
        CategoryProductItem(com.example.shoppingapp.R.drawable.boy, "Kurti", "Women"),
        CategoryProductItem(com.example.shoppingapp.R.drawable.boy, "Frock", "Kids")
    )

    val sections = categories.map { category ->
        CategorySection(
            category = category,
            products = allProducts.filter { it.categoryName == category.name }
        )
    }

    var selectedCategory by remember { mutableStateOf(categories[0]) }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "CATEGORIES",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {

                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }

                    IconButton(onClick = { }) {
                        Icon(
                            painter = painterResource(id = com.example.shoppingapp.R.drawable.heart11),
                            contentDescription = "Wishlist",
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(onClick = { }) {
                        Icon(
                            painter = painterResource(id = com.example.shoppingapp.R.drawable.shopping_cart),
                            contentDescription = "Cart",
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            // LEFT SIDEBAR
            CategorySidebar(
                categories = categories,
                selectedCategory = selectedCategory,
                onCategorySelected = {
                    selectedCategory = it
                    coroutineScope.launch {
                        val index = sections.indexOfFirst { s -> s.category == it }
                        if (index != -1) {
                            listState.animateScrollToItem(index)
                        }
                    }
                }
            )

            // RIGHT CONTENT
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(sections) { section ->

                    Text(
                        text = section.category.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.heightIn(max = 400.dp),
                        userScrollEnabled = false
                    ) {
                        items(section.products) { product ->
                            CategoryProductCard(product)
                        }
                    }
                }
            }
        }
    }
}


// -------------------- SIDEBAR --------------------

@Composable
fun CategorySidebar(
    categories: List<Category>,
    selectedCategory: Category,
    onCategorySelected: (Category) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .width(90.dp)
            .fillMaxHeight()
            .background(Color.White),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            CategoryItem(
                category = category,
                isSelected = category == selectedCategory,
                onClick = { onCategorySelected(category) }
            )
        }
    }
}


// -------------------- CATEGORY ITEM --------------------

@Composable
fun CategoryItem(
    category: Category,
    isSelected: Boolean,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f)
        ) {

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF0F0F0)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = category.iconRes),
                    contentDescription = category.name,
                    modifier = Modifier.size(40.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = category.name,
                fontSize = 10.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (isSelected) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(70.dp)
                    .background(
                        color = Color(0xFF28942B),
                        shape = RoundedCornerShape(topStart = 50.dp, bottomStart = 50.dp)
                    )
            )
        }
    }
}


// -------------------- PRODUCT CARD --------------------

@Composable
fun CategoryProductCard(product: CategoryProductItem) {

    Column(
        modifier = Modifier
            .padding(8.dp)
    ) {

        Image(
            painter = painterResource(id = product.imageRes),
            contentDescription = product.categoryProductName,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = product.categoryProductName,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}