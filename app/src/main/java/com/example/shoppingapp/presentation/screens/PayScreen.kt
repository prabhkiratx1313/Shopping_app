package com.example.shoppingapp.presentation.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.shoppingapp.R
import com.example.shoppingapp.presentation.components.OrderPlacedDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PayScreen(navController: NavController) {

    var showOrderDialog by remember { mutableStateOf(value = false) }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(Color.White),
                title = {
                    Text(
                        text = "REVIEW YOUR ORDER",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.arrowback),
                            contentDescription = "back button"
                        )
                    }
                }
            )
        },
        bottomBar = {
            Column {
                HorizontalDivider(
                    color = Color.LightGray,
                    thickness = 0.5.dp
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Rs. 9401", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "VIEW PRICE DETAILS",
                            fontWeight = FontWeight.SemiBold,
                            color = colorResource(R.color.teal_700)
                        )
                    }
                    Card(
                        shape = RoundedCornerShape(4.dp),
                        colors = CardDefaults.cardColors(colorResource(R.color.teal_700)),
                        onClick = {
                            showOrderDialog = true
                        }
                    ) {
                        Text(
                            text = "Place Order",
                            fontSize = 16.sp,
                            modifier = Modifier.padding(12.dp),
                            color = Color.White
                        )
                    }
                }
            }

            if (showOrderDialog) {
                OrderPlacedDialog(
                    onDismiss = { showOrderDialog = false },
                    onConfirm = {
                        showOrderDialog = false
                        navController.popBackStack()
                    }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            HorizontalDivider(
                color = Color.LightGray,
                thickness = 0.5.dp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Product Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(150.dp, 150.dp)
                            .padding(horizontal = 12.dp)
                    ) {
                        androidx.compose.foundation.Image(
                            painter = painterResource(R.drawable.women_image),
                            contentDescription = "women image"
                        )
                    }

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Suits Light full Neck",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Rs. 10000",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "No Returns-only Exchange",
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row {
                            Text(text = "size: M", fontSize = 16.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Qty: 1", fontSize = 16.sp, color = Color.Gray)
                        }
                    }
                }

                // Sold by row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(text = "sold by:", color = Color.Gray)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "GROWTH TEXTILE PRIVATE LIMITED", color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Price Details Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Price Details", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Icon(
                        painter = painterResource(R.drawable.arrowup),
                        tint = Color.Black,
                        contentDescription = null
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Total Product Price", color = Color.Gray, fontSize = 14.sp)
                    Text(text = "+ Rs. 10000", color = Color.Gray, fontSize = 14.sp)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Total Discount", color = Color.Green, fontSize = 14.sp)
                    Text(text = "- Rs. 599", color = Color.Gray, fontSize = 14.sp)
                }

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    color = Color.Gray,
                    thickness = 0.5.dp
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Order Total", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Rs. 9401", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
@Preview
fun Pay() {
    PayScreen(navController = rememberNavController())
}