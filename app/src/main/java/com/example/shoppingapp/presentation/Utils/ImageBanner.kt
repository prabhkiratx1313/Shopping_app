package com.example.shoppingapp.presentation.Utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.shoppingapp.R
import com.example.shoppingapp.domain.models.BannerDataModule
import kotlinx.coroutines.delay


@Composable
fun Banner(
    banners: List<BannerDataModule>
) {
    if (banners.isEmpty()) return

    val pagerState = rememberPagerState(
        pageCount = { banners.size }
    )
    val scope = rememberCoroutineScope()

    // Auto scroll
    LaunchedEffect(Unit) {
        while (true) {
            delay(1500)
            val nextPage = (pagerState.currentPage + 1) % banners.size
            pagerState.animateScrollToPage(nextPage)
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        ) { page ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp),
                elevation = CardDefaults.elevatedCardElevation(8.dp)
            ) {
                AsyncImage(
                    model = banners[page].image,
                    contentDescription = banners[page].name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }

        PageIndicator(
            pageCount = banners.size,
            currentPage = pagerState.currentPage

        )
    }
}
@Composable
fun PageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(top = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { index ->
            IndicatorDot(
                isSelected = index == currentPage
            )
        }
    }
}
@Composable
fun SelectedDot(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(5.dp))
            .height(10.dp)
            .width(28.dp)
            .background(
                color = colorResource(id = R.color.orange).copy(alpha = 0.8f)
            )
    )
}

@Composable
fun IndicatorDot(
    isSelected: Boolean,
    modifier: Modifier = Modifier
) {
    if (isSelected) {
        SelectedDot(modifier)
    } else {
        Box(
            modifier = modifier
                .clip(CircleShape)
                .size(8.dp)
                .background(
                    color = colorResource(id = R.color.orangge).copy(alpha = 0.5f)
                )
        )
    }
}
data class BannerDataModel(
    val id: String,
    val name: String,
    val image: String // URL from Supabase storage
)


