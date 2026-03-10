package com.example.shoppingapp.presentation.components

import androidx.compose.material3.Text



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// This is the Category product card used in Category Screen

@Composable
fun CategoryProductCard(
    product: CategoryProductItem
) {
    Card(
        modifier = Modifier
            .width(100.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = product.image),
                contentDescription = "product image",
                modifier = Modifier
                    .clip(CircleShape)
                    .size(60.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.CategoryProductName,
                color = Color.Gray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

data class CategoryProductItem(
    val image: Int,
    val CategoryProductName: String,
    val categoryName: String
)