package com.example.shoppingapp.presentation.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingapp.R
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.presentation.navigation.Routes
import com.example.shoppingapp.presentation.viewModels.ShoppingAppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EachProductDetailsScreenUi(
    viewModel: ShoppingAppViewModel = hiltViewModel(),
    navController: NavController,
    productID: String
) {

    val state = viewModel.getProductByIdState.collectAsStateWithLifecycle()
    val scrollBehavior =
        TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    var selectedSize by remember { mutableStateOf("M") }
    var quantity by remember { mutableIntStateOf(1) }
    var isFavorite by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.getProductById(productID)
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),

        topBar = {
            TopAppBar(
                title = { Text("") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(com.example.shoppingapp.R.drawable.arrowback),
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {

                    IconButton(
                        onClick = {
                            navController.navigate(Routes.SearchBarScreen)
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.search),
                            contentDescription = "Search"
                        )
                    }

                    IconButton(
                        onClick = {
                            navController.navigate(Routes.CartScreen)
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.shopping_cart),
                            contentDescription = "Cart"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        }

    ) { innerPadding ->

        when {

            state.value.isLoading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            state.value.errorMessage != null -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = state.value.errorMessage!!)
                }
            }

            state.value.userData != null -> {

                val product = state.value.userData!!

                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {

                    // Product Image
                    Box(Modifier.height(300.dp)) {
                        AsyncImage(
                            model = product.image,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Column(Modifier.padding(16.dp)) {

                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Rs ${product.price}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        // Size
                        Text(
                            text = "Size",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("S", "M", "L", "XL").forEach { size ->
                                OutlinedButton(
                                    onClick = { selectedSize = size },
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor =
                                        if (selectedSize == size)
                                            MaterialTheme.colorScheme.primary
                                        else Color.Transparent,
                                        contentColor =
                                        if (selectedSize == size)
                                            Color.White
                                        else MaterialTheme.colorScheme.primary
                                    )
                                ) {
                                    Text(size)
                                }
                            }
                        }

                        // Quantity
                        Text(
                            text = "Quantity",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                        )

                        Row(
                            modifier = Modifier
                                .background(
                                    colorResource(R.color.teal_700),
                                    shape = MaterialTheme.shapes.medium
                                )
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            IconButton(onClick = { if (quantity > 1) quantity-- }) {
                                Text("-", fontSize = MaterialTheme.typography.headlineSmall.fontSize)
                            }

                            Text(
                                text = quantity.toString(),
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White
                            )

                            IconButton(onClick = { quantity++ }) {
                                Text("+", fontSize = MaterialTheme.typography.headlineSmall.fontSize)
                            }
                        }

                        // Description
                        Text(
                            text = "Description",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                        )

                        Text(text = product.description)

                        Spacer(modifier = Modifier.height(16.dp))

                        // Add To Cart
                        Button(
                            onClick = {
                                val cartItem = CartDataModels(
                                    name = product.name,
                                    image = product.image,
                                    price = product.price,
                                    quantity = quantity.toString(),
                                    //size = selectedSize,
                                    productId = product.productId,
                                    description = product.description,
                                    category = product.category
                                )
                                viewModel.addToCart(cartItem)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                colorResource(R.color.teal_700)
                            )
                        ) {
                            Text("Add to Cart")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Buy Now
                        Button(
                            onClick = {
                                navController.navigate(
                                    Routes.CheckoutScreen(productID)
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                colorResource(R.color.teal_700)
                            )
                        ) {
                            Text("Buy Now")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Wishlist
                        OutlinedButton(
                            onClick = {
                                isFavorite = !isFavorite
                                viewModel.addToFav(product)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Icon(
                                imageVector =
                                if (isFavorite) Icons.Default.Favorite
                                else Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite"
                            )

                            Spacer(Modifier.width(8.dp))

                            Text("Add to Wishlist")
                        }
                    }
                }
            }
        }
    }
}