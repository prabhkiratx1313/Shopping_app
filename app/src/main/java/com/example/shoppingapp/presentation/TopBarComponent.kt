package com.example.shoppingapp.presentation


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.shoppingapp.R
import com.example.shoppingapp.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent(
    scrollBehavior: TopAppBarScrollBehavior,
    navController: NavController
) {

    TopAppBar(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White),

        title = {
            Column {
                Text(
                    text = "Hello,",
                    color = Color.Black,
                    fontSize = 14.sp,
                    lineHeight = 16.sp
                )

                Text(
                    text = "Prabhkirat",
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 16.sp
                )
            }
        },

        // 🔹 Left Profile Icon
        navigationIcon = {
            IconButton(
                onClick = {
                    navController.navigate(Routes.ProfileScreen)
                }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "Navigate to Profile",
                    tint = Color.Unspecified
                )
            }
        },

        // 🔹 Right Side Icons
        actions = {

            // Wishlist
            IconButton(
                onClick = {
                    navController.navigate(Routes.WishListScreen)
                }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.heart11),
                    contentDescription = "Wishlist"
                )
            }

            // Notification
            IconButton(onClick = { }) {
                Icon(
                    painter = painterResource(id = R.drawable.bell),
                    contentDescription = "Notification"
                )
            }

            // Cart
            IconButton(
                onClick = {
                    navController.navigate(Routes.CartScreen)
                }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.shopping_cart),
                    contentDescription = "Cart"
                )
            }
        },

        scrollBehavior = scrollBehavior,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}