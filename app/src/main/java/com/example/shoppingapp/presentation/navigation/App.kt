package com.example.shoppingapp.presentation.navigation

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import com.example.shoppingapp.presentation.screens.AllCategoriesScreenUi
import com.example.shoppingapp.presentation.screens.CartScreenUi
import com.example.shoppingapp.presentation.screens.CategoryScreen
import com.example.shoppingapp.presentation.screens.CheckOutScreenUi
import com.example.shoppingapp.presentation.screens.EachCategoryProductScreenUi
import com.example.shoppingapp.presentation.screens.EachProductDetailsScreenUi
import com.example.shoppingapp.presentation.screens.GetAllFav
import com.example.shoppingapp.presentation.screens.GetAllProducts
import com.example.shoppingapp.presentation.screens.HomeScreenUi
import com.example.shoppingapp.presentation.screens.LoginScreenUi
import com.example.shoppingapp.presentation.screens.MeeshoMallScreen
import com.example.shoppingapp.presentation.screens.MyOrderScreen
import com.example.shoppingapp.presentation.screens.PayScreen
import com.example.shoppingapp.presentation.screens.ProfileScreenUi
import com.example.shoppingapp.presentation.screens.SearchBarScreen
import com.example.shoppingapp.presentation.screens.SignUpScreenUi
import com.google.firebase.auth.FirebaseAuth

//@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
//@Composable
//fun App(
//    firebaseAuth: FirebaseAuth,
//    payTest: () -> Unit
//) {
//
//    val navController = rememberNavController()
//
//    var selectedItem by remember { mutableIntStateOf(0) }
//
//    val navBackStackEntry by navController.currentBackStackEntryAsState()
//    val currentDestination = navBackStackEntry?.destination?.route
//
//    var shouldShowBottomBar by remember { mutableStateOf(false) }
//
//    LaunchedEffect(currentDestination) {
//        shouldShowBottomBar = when (currentDestination) {
//            Routes.HomeScreen::class.qualifiedName,
//            Routes.CategoryScreen::class.qualifiedName,
//            Routes.MeeshoMallScreen::class.qualifiedName,
//            Routes.MyOrderScreen::class.qualifiedName -> true
//            else -> false
//        }
//    }
//
//    val bottomNavItems = listOf(
//        BottomNavItem(
//            name = "Home",
//            icon = painterResource(R.drawable.home),
//            unselectedIcon = painterResource(R.drawable.home)
//        ),
//        BottomNavItem(
//            name = "Categories",
//            icon = painterResource(R.drawable.category),
//            unselectedIcon = painterResource(R.drawable.category)
//        ),
//        BottomNavItem(
//            name = "Mall",
//            icon = painterResource(R.drawable.mall),
//            unselectedIcon = painterResource(R.drawable.mall)
//        ),
//        BottomNavItem(
//            name = "My Orders",
//            icon = painterResource(R.drawable.order),
//            unselectedIcon = painterResource(R.drawable.order)
//        )
//    )
//
//    val startScreen =
//        if (firebaseAuth.currentUser == null) {
//            SubNavigation.LoginSignUpScreen
//        } else {
//            SubNavigation.MainHomeScreen
//        }
//
//    Scaffold(
//        modifier = Modifier
//            .fillMaxSize()
//            .windowInsetsPadding(WindowInsets.navigationBars),
//
//        bottomBar = {
//            AnimatedVisibility(visible = shouldShowBottomBar) {
//                NavigationBar(containerColor = Color.White) {
//                    bottomNavItems.forEachIndexed { index, item ->
//                        NavigationBarItem(
//                            selected = selectedItem == index,
//                            onClick = {
//                                selectedItem = index
//                                when (index) {
//                                    0 -> navController.navigate(Routes.HomeScreen)
//                                    1 -> navController.navigate(Routes.CategoryScreen)
//                                    2 -> navController.navigate(Routes.MeeshoMallScreen)
//                                    3 -> navController.navigate(Routes.MyOrderScreen)
//                                }
//                            },
//                            icon = {
//                                Icon(
//                                    painter = item.icon,
//                                    contentDescription = item.name,
//                                    modifier = Modifier.size(24.dp),
//                                    tint = if (selectedItem == index) Color.Black else Color.Gray
//                                )
//                            },
//                            label = {
//                                Text(
//                                    text = item.name,
//                                    color = if (selectedItem == index) Color.Black else Color.Gray
//                                )
//                            },
//                            colors = NavigationBarItemDefaults.colors(
//                                indicatorColor = Color.Transparent
//                            )
//                        )
//                    }
//                }
//            }
//        }
//
//    ) {
//
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(bottom = if (shouldShowBottomBar) 45.dp else 0.dp)
//        ) {
//
//            NavHost(
//                navController = navController,
//                startDestination = startScreen
//            ) {
//
//                // ---------------- AUTH GRAPH ----------------
//                navigation<SubNavigation.LoginSignUpScreen>(
//                    startDestination = Routes.LoginScreen
//                ) {
//                    composable<Routes.LoginScreen> {
//                        LoginScreenUi(navController = navController)
//                    }
//                    composable<Routes.SignUpScreen> {
//                        SignUpScreenUi(navController = navController)
//                    }
//                }
//
//                // ---------------- MAIN GRAPH ----------------
//                navigation<SubNavigation.MainHomeScreen>(
//                    startDestination = Routes.HomeScreen
//                ) {
//                    composable<Routes.HomeScreen> {
//                        HomeScreenUi(navController = navController)
//                    }
//                    composable<Routes.CategoryScreen> {
//                        CategoryScreen(navController = navController)
//                    }
//                    composable<Routes.MeeshoMallScreen> {
//                        MeeshoMallScreen(navController = navController)
//                    }
//                    composable<Routes.MyOrderScreen> {
//                        MyOrderScreen(navController = navController)
//                    }
//                    composable<Routes.ProfileScreen> {
//                        ProfileScreenUi(
//                            firebaseAuth = firebaseAuth,
//                            navController = navController
//                        )
//                    }
//                    composable<Routes.WishListScreen> {
//                        GetAllFav(navController = navController)
//                    }
//                    composable<Routes.CartScreen> {
//                        CartScreenUi(navController = navController)
//                    }
//                    composable<Routes.SearchBarScreen> {
//                        SearchBarScreen(navController = navController)
//                    }
//                    composable<Routes.SeeAllProductsScreen> {
//                        GetAllProducts(navController = navController)
//                    }
//                    composable<Routes.AllCategoriesScreen> {
//                        AllCategoriesScreenUi(navController = navController)
//                    }
//                    composable<Routes.PayScreen> {
//                        PayScreen(navController = navController)
//                    }
//
//                    // -------- With Arguments --------
//                    composable<Routes.EachProductDetailsScreen> {
//                        val args = it.toRoute<Routes.EachProductDetailsScreen>()
//                        EachProductDetailsScreenUi(
//                            productID = args.productId,
//                            navController = navController
//                        )
//                    }
//                    composable<Routes.EachCategoryItemsScreen> {
//                        val args = it.toRoute<Routes.EachCategoryItemsScreen>()
//                        EachCategoryProductScreenUi(
//                            categoryName = args.categoryName,
//                            navController = navController
//                        )
//                    }
//                    composable<Routes.CheckoutScreen> {
//                        val args = it.toRoute<Routes.CheckoutScreen>()
//                        CheckOutScreenUi(
//                            productID = args.productId,
//                            navController = navController,
//                            pay = payTest
//                        )
//                    }
//                }
//            }
//        }
//    }
//}
//
//data class BottomNavItem(
//    val name: String,
//    val icon: androidx.compose.ui.graphics.painter.Painter,
//    val unselectedIcon: androidx.compose.ui.graphics.painter.Painter
//)

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import com.example.shoppingapp.R
import com.example.shoppingapp.presentation.screens.AllCategoriesScreenUi
import com.example.shoppingapp.presentation.screens.CartScreenUi
import com.example.shoppingapp.presentation.screens.CategoryScreen
import com.example.shoppingapp.presentation.screens.CheckOutScreenUi
import com.example.shoppingapp.presentation.screens.EachCategoryProductScreenUi
import com.example.shoppingapp.presentation.screens.EachProductDetailsScreenUi
import com.example.shoppingapp.presentation.screens.GetAllFav
import com.example.shoppingapp.presentation.screens.GetAllProducts
import com.example.shoppingapp.presentation.screens.HomeScreenUi
import com.example.shoppingapp.presentation.screens.LoginScreenUi
import com.example.shoppingapp.presentation.screens.MeeshoMallScreen
import com.example.shoppingapp.presentation.screens.MyOrderScreen
import com.example.shoppingapp.presentation.screens.PayScreen
import com.example.shoppingapp.presentation.screens.ProfileScreenUi
import com.example.shoppingapp.presentation.screens.SearchBarScreen
import com.example.shoppingapp.presentation.screens.SignUpScreenUi

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun App(
    firebaseAuth: FirebaseAuth,
    payTest: () -> Unit
) {

    val navController = rememberNavController()

    var selectedItem by remember { mutableIntStateOf(0) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    var shouldShowBottomBar by remember { mutableStateOf(false) }

    LaunchedEffect(currentDestination) {
        shouldShowBottomBar = when (currentDestination) {
            Routes.HomeScreen::class.qualifiedName,
            Routes.CategoryScreen::class.qualifiedName,
            Routes.MeeshoMallScreen::class.qualifiedName,
            Routes.MyOrderScreen::class.qualifiedName -> true
            else -> false
        }
    }

    val bottomNavItems = listOf(
        BottomNavItem(
            name = "Home",
            icon = painterResource(R.drawable.home),
            unselectedIcon = painterResource(R.drawable.home)
        ),
        BottomNavItem(
            name = "Categories",
            icon = painterResource(R.drawable.category),
            unselectedIcon = painterResource(R.drawable.category)
        ),
        BottomNavItem(
            name = "Mall",
            icon = painterResource(R.drawable.mall),
            unselectedIcon = painterResource(R.drawable.mall)
        ),
        BottomNavItem(
            name = "My Orders",
            icon = painterResource(R.drawable.order),
            unselectedIcon = painterResource(R.drawable.order)
        )
    )

    val startScreen =
        if (firebaseAuth.currentUser == null) {
            SubNavigation.LoginSignUpScreen
        } else {
            SubNavigation.MainHomeScreen
        }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.navigationBars),

        bottomBar = {
            AnimatedVisibility(visible = shouldShowBottomBar) {
                NavigationBar(containerColor = Color.White) {
                    bottomNavItems.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedItem == index,
                            onClick = {
                                selectedItem = index
                                when (index) {
                                    0 -> navController.navigate(Routes.HomeScreen)
                                    1 -> navController.navigate(Routes.CategoryScreen)
                                    2 -> navController.navigate(Routes.MeeshoMallScreen)
                                    3 -> navController.navigate(Routes.MyOrderScreen)
                                }
                            },
                            icon = {
                                Icon(
                                    painter = item.icon,
                                    contentDescription = item.name,
                                    modifier = Modifier.size(24.dp),
                                    tint = Color.Unspecified
                                )
                            },
                            label = {
                                Text(
                                    text = item.name,
                                    color = if (selectedItem == index) Color.Black else Color.Gray
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = Color.Transparent,
                                selectedIconColor = Color.Unspecified,
                                unselectedIconColor = Color.Unspecified
                            )
                        )
                    }
                }
            }
        }

    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = if (shouldShowBottomBar) 45.dp else 0.dp)
        ) {

            NavHost(
                navController = navController,
                startDestination = startScreen
            ) {

                // ---------------- AUTH GRAPH ----------------
                navigation<SubNavigation.LoginSignUpScreen>(
                    startDestination = Routes.LoginScreen
                ) {
                    composable<Routes.LoginScreen> {
                        LoginScreenUi(navController = navController)
                    }
                    composable<Routes.SignUpScreen> {
                        SignUpScreenUi(navController = navController)
                    }
                }

                // ---------------- MAIN GRAPH ----------------
                navigation<SubNavigation.MainHomeScreen>(
                    startDestination = Routes.HomeScreen
                ) {
                    composable<Routes.HomeScreen> {
                        HomeScreenUi(navController = navController)
                    }
                    composable<Routes.CategoryScreen> {
                        CategoryScreen(navController = navController)
                    }
                    composable<Routes.MeeshoMallScreen> {
                        MeeshoMallScreen(navController = navController)
                    }
                    composable<Routes.MyOrderScreen> {
                        MyOrderScreen(navController = navController)
                    }
                    composable<Routes.ProfileScreen> {
                        ProfileScreenUi(
                            firebaseAuth = firebaseAuth,
                            navController = navController
                        )
                    }
                    composable<Routes.WishListScreen> {
                        GetAllFav(navController = navController)
                    }
                    composable<Routes.CartScreen> {
                        CartScreenUi(navController = navController)
                    }
                    composable<Routes.SearchBarScreen> {
                        SearchBarScreen(navController = navController)
                    }
                    composable<Routes.SeeAllProductsScreen> {
                        GetAllProducts(navController = navController)
                    }
                    composable<Routes.AllCategoriesScreen> {
                        AllCategoriesScreenUi(navController = navController)
                    }
                    composable<Routes.PayScreen> {
                        PayScreen(navController = navController)
                    }

                    // -------- With Arguments --------
                    composable<Routes.EachProductDetailsScreen> {
                        val args = it.toRoute<Routes.EachProductDetailsScreen>()
                        EachProductDetailsScreenUi(
                            productID = args.productId,
                            navController = navController
                        )
                    }
                    composable<Routes.EachCategoryItemsScreen> {
                        val args = it.toRoute<Routes.EachCategoryItemsScreen>()
                        EachCategoryProductScreenUi(
                            categoryName = args.categoryName,
                            navController = navController
                        )
                    }
                    composable<Routes.CheckoutScreen> {
                        val args = it.toRoute<Routes.CheckoutScreen>()
                        CheckOutScreenUi(
                            productID = args.productId,
                            navController = navController,
                            pay = payTest
                        )
                    }
                }
            }
        }
    }
}

data class BottomNavItem(
    val name: String,
    val icon: androidx.compose.ui.graphics.painter.Painter,
    val unselectedIcon: androidx.compose.ui.graphics.painter.Painter
)