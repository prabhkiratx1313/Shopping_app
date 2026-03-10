//package com.example.shoppingapp.presentation.screens
//
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//import androidx.navigation.compose.rememberNavController
//import com.example.shoppingapp.R
//import com.example.shoppingapp.presentation.components.OutlinedCardForSearchScreen
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun SearchBarScreen(
//    navController: NavController
//) {
//
//    Scaffold(
//        modifier = Modifier.systemBarsPadding(),
//
//        topBar = {
//
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .background(Color.White)
//                    .padding(horizontal = 12.dp, vertical = 8.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//
//                IconButton(
//                    onClick = { navController.popBackStack() }
//                ) {
//                    Icon(
//                        painter = painterResource(id = R.drawable.arrowback),
//                        contentDescription = "Back"
//                    )
//                }
//
//                Spacer(modifier = Modifier.width(8.dp))
//
//                OutlinedCardForSearchScreen()
//            }
//        }
//
//    ) { innerPadding ->
//
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//                .verticalScroll(rememberScrollState())
//                .background(Color.White)
//        ) {
//
//            HorizontalDivider(
//                modifier = Modifier.padding(vertical = 4.dp),
//                color = Color.LightGray,
//                thickness = 0.5.dp
//            )
//
//            Spacer(modifier = Modifier.height(12.dp))
//
//            Text(
//                text = "Popular Searches",
//                modifier = Modifier.padding(horizontal = 16.dp),
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Bold
//            )
//
//            Spacer(modifier = Modifier.height(12.dp))
//
//            // 🔹 Popular Search Rows
//            SearchRow("saree", "kurti", "tshirt")
//            SearchRow("top for women", "kurti set", "watch")
//            SearchRow("earring", "shoes", "palazzo")
//            SearchRow("slipper", "bangle", "tshirt for women")
//
//            Spacer(modifier = Modifier.height(20.dp))
//
//            Image(
//                painter = painterResource(id = R.drawable.search),
//                contentDescription = null,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(16.dp)
//            )
//        }
//    }
//}
//@Composable
//fun SearchRow(text1: String, text2: String, text3: String) {
//
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 6.dp),
//        horizontalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//
//        OutlinedCardForSearchScreen(product = text1)
//        OutlinedCardForSearchScreen(product = text2)
//        OutlinedCardForSearchScreen(product = text3)
//    }
//}
//@Preview(showBackground = true)
//@Composable
//fun SearchBarScreenPreview() {
//    SearchBarScreen(navController = rememberNavController())
//}
package com.example.shoppingapp.presentation.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.shoppingapp.R
import com.example.shoppingapp.presentation.components.OutlinedCardForSearchScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBarScreen(
    navController: NavController
) {

    Scaffold(
        modifier = Modifier.systemBarsPadding(),

        topBar = {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = { navController.popBackStack() }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.arrowback),
                        contentDescription = "Back"
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                OutlinedCardForSearchScreen(product = "")
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .background(Color.White)
        ) {

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 4.dp),
                color = Color.LightGray,
                thickness = 0.5.dp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Popular Searches",
                modifier = Modifier.padding(horizontal = 16.dp),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            SearchRow("saree", "kurti", "tshirt")
            SearchRow("top for women", "kurti set", "watch")
            SearchRow("earring", "shoes", "palazzo")
            SearchRow("slipper", "bangle", "tshirt for women")

            Spacer(modifier = Modifier.height(20.dp))

            Image(
                painter = painterResource(id = R.drawable.search),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun SearchRow(text1: String, text2: String, text3: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedCardForSearchScreen(product = text1)
        OutlinedCardForSearchScreen(product = text2)
        OutlinedCardForSearchScreen(product = text3)
    }
}

@Preview(showBackground = true)
@Composable
fun SearchBarScreenPreview() {
    SearchBarScreen(navController = rememberNavController())
}