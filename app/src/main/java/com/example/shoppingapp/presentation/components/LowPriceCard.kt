package com.example.shoppingapp.presentation.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.R
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LowPriceCard(cardData: LowPriceCardItem) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // OUTER GRADIENT BORDER
        Box(
            modifier = Modifier
                .size(width = 115.dp, height = 125.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFACF2E),
                            Color(0xFF8C0748)
                        )
                    ),
                    shape = RoundedCornerShape(4.dp)
                )
                .padding(start = 4.dp, top = 4.dp, end = 6.dp, bottom = 6.dp)
        ) {

            // INNER CARD
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .shadow(2.dp, RoundedCornerShape(4.dp))
                    .clip(RoundedCornerShape(4.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFF8EDC9),
                                Color(0xFFD2AC40)
                            )
                        )
                    ),
                contentAlignment = Alignment.BottomCenter
            ) {

                Image(
                    painter = painterResource(id = cardData.image),
                    contentDescription = "product image"
                )

                // PRICE BADGE
                Card(
                    modifier = Modifier
                        .padding(bottom = 8.dp)
                        .size(width = 45.dp, height = 28.dp)
                        .align(Alignment.BottomEnd),
                    shape = RoundedCornerShape(
                        topStart = 12.dp,
                        bottomStart = 12.dp
                    ),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    )
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFFFACF2E),
                                        Color(0xFFD2A706)
                                    )
                                )
                            )
                            .padding(2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = "Under",
                            fontSize = 10.sp,
                            lineHeight = 10.sp,
                            color = Color(0xFF8C0748)
                        )

                        Text(
                            text = cardData.price,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 10.sp,
                            color = Color(0xFF8C0748)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = cardData.cardName,
            color = Color.Black
        )
    }
}

data class LowPriceCardItem(
    val image: Int,
    val price: String,
    val cardName: String
)
//@Preview(showBackground = true)
//@Composable
//fun PreviewLowPriceCard() {
//    LowPriceCard(
//        LowPriceCardItem(
//            image = R.drawable.carousel_pic_1,   // replace with your drawable
//            price = "₹299",
//            cardName = "Kids Boys"
//        )
//    )
//}