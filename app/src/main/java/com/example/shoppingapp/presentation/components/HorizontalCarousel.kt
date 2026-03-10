package com.example.shoppingapp.presentation.components

import com.example.shoppingapp.R


import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import androidx.compose.material3.ExperimentalMaterial3Api




@Composable
fun HorizontalCarousel() {

    val items = listOf(
        R.drawable.carousel_pic_1,
        R.drawable.carousel_pic_2,
        R.drawable.carousel_pic_3
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items) { image ->

            Image(
                painter = painterResource(id = image),
                contentDescription = null,
                modifier = Modifier
                    .width(186.dp)
                    .height(205.dp),
                contentScale = ContentScale.Crop
            )
        }
    }
}