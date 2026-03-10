package com.example.shoppingapp.domain.models

import androidx.compose.ui.graphics.vector.ImageVector

data class BannerDataModule(
    val name : String = "",
    val image : String = "",
    val date : Long = System.currentTimeMillis()
)
