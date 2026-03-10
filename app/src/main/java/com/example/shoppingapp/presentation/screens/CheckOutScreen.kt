//package com.example.shoppingapp.presentation.screens
//
//import androidx.compose.foundation.border
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.RadioButton
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.res.colorResource
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.unit.dp
//import androidx.hilt.navigation.compose.hiltViewModel
//import androidx.lifecycle.compose.collectAsStateWithLifecycle
//import androidx.navigation.NavHostController
//import coil.compose.AsyncImage
//import com.example.shoppingapp.R
//import com.example.shoppingapp.presentation.navigation.Routes
//import com.example.shoppingapp.presentation.viewModels.ShoppingAppViewModel
//import java.lang.reflect.Modifier
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun CheckOutScreenUi(
//    viewModel: ShoppingAppViewModel = hiltViewModel(),
//    navController: NavHostController,
//    productID: String,
//    pay: () -> Unit
//) {
//
//    val state = viewModel.getProductByIdState.collectAsStateWithLifecycle()
//    val productData = state.value.userData
//
//    var email = remember { mutableStateOf("") }
//    var country = remember { mutableStateOf("") }
//    var firstName = remember { mutableStateOf("") }
//    var lastName = remember { mutableStateOf("") }
//    var address = remember { mutableStateOf("") }
//    var city = remember { mutableStateOf("") }
//    var postalCode = remember { mutableStateOf("") }
//    var selectedMethod = remember {
//        mutableStateOf("Standard FREE delivery over Rs.4500")
//    }
//
//    LaunchedEffect(Unit) {
//        viewModel.getProductById(productID)
//    }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = {
//                    Text(
//                        text = "SHIPPING",
//                        fontWeight = FontWeight.SemiBold
//                    )
//                },
//                navigationIcon = {
//                    IconButton(onClick = { navController.popBackStack() }) {
//                        Icon(
//                            painter = painterResource(id = R.drawable.arrowback),
//                            contentDescription = "Back"
//                        )
//                    }
//                }
//            )
//        }
//    ) { innerPadding ->
//
//        when {
//            state.value.isLoading -> {
//                Box(
//                    modifier = androidx.compose.ui.Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    CircularProgressIndicator()
//                }
//            }
//
//            state.value.errorMessage != null -> {
//                Box(
//                    modifier = androidx.compose.ui.Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text("Sorry, Unable to Get Information")
//                }
//            }
//
//            productData == null -> {
//                Box(
//                    modifier = androidx.compose.ui.Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text("No Products Available")
//                }
//            }
//
//            else -> {
//
//                Column(
//                    modifier = androidx.compose.ui.Modifier
//                        .fillMaxSize()
//                        .padding(innerPadding)
//                        .verticalScroll(rememberScrollState())
//                        .padding(16.dp)
//                ) {
//
//                    // Product Info
//                    Row(verticalAlignment = Alignment.CenterVertically) {
//
//                        AsyncImage(
//                            model = productData.image,
//                            contentDescription = null,
//                            modifier = androidx.compose.ui.Modifier
//                                .size(80.dp)
//                                .border(1.dp, Color.Gray)
//                        )
//
//                        Spacer(modifier = androidx.compose.ui.Modifier.width(16.dp))
//
//                        Column {
//                            Text(
//                                text = productData.name,
//                                style = MaterialTheme.typography.bodyLarge
//                            )
//                            Text(
//                                text = "₹${productData.finalPrice}",
//                                fontWeight = FontWeight.Bold
//                            )
//                        }
//                    }
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(16.dp))
//
//                    // Contact Information
//                    Text(
//                        text = "Contact Information",
//                        style = MaterialTheme.typography.headlineSmall
//                    )
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))
//
//                    OutlinedTextField(
//                        value = email.value,
//                        onValueChange = { email.value = it },
//                        modifier = androidx.compose.ui.Modifier.fillMaxWidth(),
//                        label = { Text("Email") },
//                        keyboardOptions = KeyboardOptions(
//                            keyboardType = KeyboardType.Email
//                        )
//                    )
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(16.dp))
//
//                    // Shipping Address
//                    Text(
//                        text = "Shipping Address",
//                        style = MaterialTheme.typography.headlineSmall
//                    )
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))
//
//                    OutlinedTextField(
//                        value = country.value,
//                        onValueChange = { country.value = it },
//                        modifier = androidx.compose.ui.Modifier.fillMaxWidth(),
//                        label = { Text("Country/Region") }
//                    )
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))
//
//                    Row {
//                        OutlinedTextField(
//                            value = firstName.value,
//                            onValueChange = { firstName.value = it },
//                            modifier = androidx.compose.ui.Modifier
//                                .weight(1f)
//                                .padding(end = 8.dp),
//                            label = { Text("First Name") }
//                        )
//
//                        OutlinedTextField(
//                            value = lastName.value,
//                            onValueChange = { lastName.value = it },
//                            modifier = androidx.compose.ui.Modifier.weight(1f),
//                            label = { Text("Last Name") }
//                        )
//                    }
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))
//
//                    OutlinedTextField(
//                        value = address.value,
//                        onValueChange = { address.value = it },
//                        modifier = androidx.compose.ui.Modifier.fillMaxWidth(),
//                        label = { Text("Address") }
//                    )
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))
//
//                    Row {
//                        OutlinedTextField(
//                            value = city.value,
//                            onValueChange = { city.value = it },
//                            modifier = androidx.compose.ui.Modifier
//                                .weight(1f)
//                                .padding(end = 8.dp),
//                            label = { Text("City") }
//                        )
//
//                        OutlinedTextField(
//                            value = postalCode.value,
//                            onValueChange = { postalCode.value = it },
//                            modifier = androidx.compose.ui.Modifier.weight(1f),
//                            label = { Text("Postal Code") }
//                        )
//                    }
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(16.dp))
//
//                    // Shipping Method
//                    Text(
//                        text = "Shipping Method",
//                        style = MaterialTheme.typography.headlineSmall
//                    )
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(8.dp))
//
//                    Row(verticalAlignment = Alignment.CenterVertically) {
//                        RadioButton(
//                            selected = selectedMethod.value ==
//                                    "Standard FREE delivery over Rs.4500",
//                            onClick = {
//                                selectedMethod.value =
//                                    "Standard FREE delivery over Rs.4500"
//                            }
//                        )
//                        Spacer(modifier = androidx.compose.ui.Modifier.width(8.dp))
//                        Text("Standard FREE delivery over Rs.4500")
//                    }
//
//                    Row(verticalAlignment = Alignment.CenterVertically) {
//                        RadioButton(
//                            selected = selectedMethod.value ==
//                                    "Cash on delivery Rs.50",
//                            onClick = {
//                                selectedMethod.value =
//                                    "Cash on delivery Rs.50"
//                            }
//                        )
//                        Spacer(modifier = androidx.compose.ui.Modifier.width(8.dp))
//                        Text("Cash on delivery Rs.50")
//                    }
//
//                    Spacer(modifier = androidx.compose.ui.Modifier.height(16.dp))
//
//                    Button(
//                        onClick = {
//                            navController.navigate(Routes.PayScreen)
//                        },
//                        modifier = androidx.compose.ui.Modifier.fillMaxWidth(),
//                        colors = ButtonDefaults.buttonColors(
//                            containerColor = colorResource(id = R.color.teal_700)
//                        )
//                    ) {
//                        Text("Continue to Shipping")
//                    }
//                }
//            }
//        }
//    }
//}
package com.example.shoppingapp.presentation.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingapp.R
import com.example.shoppingapp.presentation.navigation.Routes
import com.example.shoppingapp.presentation.viewModels.ShoppingAppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckOutScreenUi(
    viewModel: ShoppingAppViewModel = hiltViewModel(),
    navController: NavController,
    productID: String,
    pay: () -> Unit
) {

    val state = viewModel.getProductByIdState.collectAsStateWithLifecycle()
    val productData = state.value.userData

    var email = remember { mutableStateOf("") }
    var country = remember { mutableStateOf("") }
    var firstName = remember { mutableStateOf("") }
    var lastName = remember { mutableStateOf("") }
    var address = remember { mutableStateOf("") }
    var city = remember { mutableStateOf("") }
    var postalCode = remember { mutableStateOf("") }
    var selectedMethod = remember {
        mutableStateOf("Standard FREE delivery over Rs.4500")
    }

    LaunchedEffect(Unit) {
        viewModel.getProductById(productID)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "SHIPPING",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.arrowback),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        when {
            state.value.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.value.errorMessage != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Sorry, Unable to Get Information")
                }
            }

            productData == null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No Products Available")
                }
            }

            else -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = productData.image,
                            contentDescription = null,
                            modifier = Modifier
                                .size(80.dp)
                                .border(1.dp, Color.Gray)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = productData.name, style = MaterialTheme.typography.bodyLarge)
                            Text(text = "₹${productData.finalPrice}", fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Contact Information", style = MaterialTheme.typography.headlineSmall)
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = email.value,
                        onValueChange = { email.value = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Email") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Shipping Address", style = MaterialTheme.typography.headlineSmall)
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = country.value,
                        onValueChange = { country.value = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Country/Region") }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row {
                        OutlinedTextField(
                            value = firstName.value,
                            onValueChange = { firstName.value = it },
                            modifier = Modifier.weight(1f).padding(end = 8.dp),
                            label = { Text("First Name") }
                        )
                        OutlinedTextField(
                            value = lastName.value,
                            onValueChange = { lastName.value = it },
                            modifier = Modifier.weight(1f),
                            label = { Text("Last Name") }
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = address.value,
                        onValueChange = { address.value = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Address") }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row {
                        OutlinedTextField(
                            value = city.value,
                            onValueChange = { city.value = it },
                            modifier = Modifier.weight(1f).padding(end = 8.dp),
                            label = { Text("City") }
                        )
                        OutlinedTextField(
                            value = postalCode.value,
                            onValueChange = { postalCode.value = it },
                            modifier = Modifier.weight(1f),
                            label = { Text("Postal Code") }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Shipping Method", style = MaterialTheme.typography.headlineSmall)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = selectedMethod.value == "Standard FREE delivery over Rs.4500",
                            onClick = { selectedMethod.value = "Standard FREE delivery over Rs.4500" }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Standard FREE delivery over Rs.4500")
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = selectedMethod.value == "Cash on delivery Rs.50",
                            onClick = { selectedMethod.value = "Cash on delivery Rs.50" }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Cash on delivery Rs.50")
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { navController.navigate(Routes.PayScreen) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(id = R.color.teal_700)
                        )
                    ) {
                        Text("Continue to Shipping")
                    }
                }
            }
        }
    }
}