//package com.example.shoppingapp.presentation
//
//import android.widget.Toast
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Email
//import androidx.compose.material.icons.filled.Lock
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material.icons.filled.Phone
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.HorizontalDivider
//import androidx.compose.material3.OutlinedButton
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextButton
//import androidx.compose.runtime.*
//import androidx.compose.runtime.R
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.colorResource
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.example.shoppingapp.presentation.Utils.CustomTextField
//
//@Preview(showBackground = true)
//@Composable
//fun SignUpScreen() {
//
//    val context = LocalContext.current
//
//    var firstName by remember { mutableStateOf("") }
//    var lastName by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    var confirmPassword by remember { mutableStateOf("") }
//    var phoneNumber by remember { mutableStateOf("") }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//
//    ) {
//
//        Text(text = "Sign Up")
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        CustomTextField(
//            value = firstName,
//            onValueChange = { firstName = it },
//            label = "First Name",
//            leadingIcon = Icons.Default.Person
//        )
//
//        CustomTextField(
//            value = lastName,
//            onValueChange = { lastName = it },
//            label = "Last Name",
//            leadingIcon = Icons.Default.Person
//        )
//
//        CustomTextField(
//            value = email,
//            onValueChange = { email = it },
//            label = "Email",
//            leadingIcon = Icons.Default.Email
//
//        )
//
//        CustomTextField(
//            value = password,
//            onValueChange = { password = it },
//            label = "Password",
//            visualTransformation = PasswordVisualTransformation(),
//            leadingIcon = Icons.Default.Lock
//
//        )
//
//        CustomTextField(
//            value = confirmPassword,
//            onValueChange = { confirmPassword = it },
//            label = "Confirm Password",
//            visualTransformation = PasswordVisualTransformation(),
//            leadingIcon = Icons.Default.Lock
//
//
//        )
//
//        CustomTextField(
//            value = phoneNumber,
//            onValueChange = { phoneNumber = it },
//            label = "Phone Number",
//            leadingIcon = Icons.Default.Phone
//
//        )
//
//        Button(
//            onClick = {
//                when {
//                    firstName.isBlank() ->
//                        Toast.makeText(context, "Please enter first name", Toast.LENGTH_SHORT).show()
//
//                    lastName.isBlank() ->
//                        Toast.makeText(context, "Please enter last name", Toast.LENGTH_SHORT).show()
//
//                    email.isBlank() ->
//                        Toast.makeText(context, "Please enter email", Toast.LENGTH_SHORT).show()
//
//                    phoneNumber.isBlank() ->
//                        Toast.makeText(context, "Please enter phone number", Toast.LENGTH_SHORT).show()
//
//                    password.isBlank() ->
//                        Toast.makeText(context, "Please enter password", Toast.LENGTH_SHORT).show()
//
//                    confirmPassword.isBlank() ->
//                        Toast.makeText(context, "Please confirm password", Toast.LENGTH_SHORT).show()
//
//                    password != confirmPassword ->
//                        Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
//
//                    else -> {
//                        Toast.makeText(context, "Signup successful 🎉", Toast.LENGTH_SHORT).show()
//                        // TODO: navigate or call ViewModel
//                    }
//                }
//            },
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(70.dp)
//                .padding(top = 24.dp),
//            shape = RoundedCornerShape(12.dp)
//        ) {
//            Text(
//                text = "Sign Up",
//                fontSize = 20.sp,
//                fontWeight = FontWeight.Bold
//            )
//        }
//
//        Row(verticalAlignment = Alignment.CenterVertically) {
//
//
//            Text(text = "Already have an account ?")
//            TextButton(onClick = {
//
//                // navigate to login screen
//
//            }) {
//                Text(text = "Login" )
//            }
//
//        }
//
//
//        Row( modifier = Modifier
//            .fillMaxWidth()
//            .padding(vertical = 15.dp), verticalAlignment = Alignment.CenterVertically ) {
//
//            HorizontalDivider(modifier = Modifier.weight(1f))
//            Text(text = "Or" , modifier = Modifier.padding(horizontal = 8.dp))
//            HorizontalDivider(modifier = Modifier.weight(1f))
//
//        }
//
//        OutlinedButton(onClick = { } ,
//            Modifier
//                .fillMaxWidth()
//                .padding(vertical = 7.dp), shape = RoundedCornerShape(8.dp), )
//        {
//            //Image(painter = painterResource(id = R.drawable.google), contentDescription = null)
//
//            Text(text = "Login with Google")
//
//
//        }
//
//
//
//
//
//    }
//}

package com.example.shoppingapp.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.shoppingapp.domain.models.UserData
import com.example.shoppingapp.presentation.Utils.CustomTextField
import com.example.shoppingapp.presentation.navigation.Routes
import com.example.shoppingapp.presentation.viewModels.ShoppingAppViewModel

@Composable
fun SignUpScreenUi(
    navController: NavController,
    viewModel: ShoppingAppViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val signUpState = viewModel.signUpScreenState.collectAsStateWithLifecycle()

    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }

    // React to sign-up success
    LaunchedEffect(signUpState.value) {
        when {
            signUpState.value.userData != null -> {
                Toast.makeText(context, "Account created successfully!", Toast.LENGTH_SHORT).show()
                navController.navigate(Routes.LoginScreen) {
                    popUpTo(Routes.SignUpScreen) { inclusive = true }
                }
            }
            signUpState.value.errorMessage != null -> {
                Toast.makeText(context, signUpState.value.errorMessage, Toast.LENGTH_LONG).show()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Create Account",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(
            value = firstName,
            onValueChange = { firstName = it },
            label = "First Name",
            leadingIcon = Icons.Default.Person
        )

        CustomTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = "Last Name",
            leadingIcon = Icons.Default.Person
        )

        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            leadingIcon = Icons.Default.Email
        )

        CustomTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = "Phone Number",
            leadingIcon = Icons.Default.Phone
        )

        CustomTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            visualTransformation = PasswordVisualTransformation(),
            leadingIcon = Icons.Default.Lock
        )

        CustomTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = "Confirm Password",
            visualTransformation = PasswordVisualTransformation(),
            leadingIcon = Icons.Default.Lock
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (signUpState.value.isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    when {
                        firstName.isBlank() ->
                            Toast.makeText(context, "Please enter first name", Toast.LENGTH_SHORT).show()
                        lastName.isBlank() ->
                            Toast.makeText(context, "Please enter last name", Toast.LENGTH_SHORT).show()
                        email.isBlank() ->
                            Toast.makeText(context, "Please enter email", Toast.LENGTH_SHORT).show()
                        phoneNumber.isBlank() ->
                            Toast.makeText(context, "Please enter phone number", Toast.LENGTH_SHORT).show()
                        password.isBlank() ->
                            Toast.makeText(context, "Please enter password", Toast.LENGTH_SHORT).show()
                        confirmPassword.isBlank() ->
                            Toast.makeText(context, "Please confirm password", Toast.LENGTH_SHORT).show()
                        password != confirmPassword ->
                            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
                        else -> {
                            viewModel.createUser(
                                UserData(
                                    firstName = firstName,
                                    lastName = lastName,
                                    email = email,
                                    password = password,
                                    phoneNumber = phoneNumber,
                                    address = "",
                                    profileImage = ""
                                )
                            )
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Sign Up", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Already have an account?")
            TextButton(onClick = {
                navController.navigate(Routes.LoginScreen) {
                    popUpTo(Routes.SignUpScreen) { inclusive = true }
                }
            }) {
                Text(text = "Login")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(text = "Continue with Google")
        }
    }
}