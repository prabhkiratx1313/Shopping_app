package com.example.shoppingapp.presentation.screens


import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.example.shoppingapp.R
import com.example.shoppingapp.domain.models.UserData
import com.example.shoppingapp.presentation.Utils.LogOutAlertDialog
import com.example.shoppingapp.presentation.navigation.SubNavigation
import com.example.shoppingapp.presentation.viewModels.ShoppingAppViewModel
import com.example.shoppingapp.domain.models.UserDataParent

import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreenUi(
    viewModel: ShoppingAppViewModel = hiltViewModel(),
    firebaseAuth: FirebaseAuth,
    navController: NavController
) {
    LaunchedEffect(key1 = true) {
        viewModel.getUserById(firebaseAuth.currentUser!!.uid)
    }

    val profileScreenState = viewModel.profileScreenState.collectAsStateWithLifecycle()
    val upDateScreenState = viewModel.upDateScreenState.collectAsStateWithLifecycle()
    val userProfileImageState = viewModel.userProfileImageState.collectAsStateWithLifecycle()

    val context = LocalContext.current

    val showDialog = remember { mutableStateOf(false) }

    val isEdting = remember { mutableStateOf(false) }
    val imageUri = rememberSaveable { mutableStateOf<Uri?>(null) }
    val imageUrl = remember { mutableStateOf("") }

    val firstName =
        remember { mutableStateOf(profileScreenState.value.userData?.userData?.firstName ?: "") }
    val lastName =
        remember { mutableStateOf(profileScreenState.value.userData?.userData?.lastName ?: "") }
    val email =
        remember { mutableStateOf(profileScreenState.value.userData?.userData?.email ?: "") }
    val phoneNumber =
        remember { mutableStateOf(profileScreenState.value.userData?.userData?.phoneNumber ?: "") }
    val address =
        remember { mutableStateOf(profileScreenState.value.userData?.userData?.address ?: "") }

    LaunchedEffect(profileScreenState.value.userData) {
        profileScreenState.value.userData?.userData?.let { userData ->
            firstName.value = userData.firstName ?: ""
            lastName.value = userData.lastName ?: ""
            email.value = userData.email ?: ""
            phoneNumber.value = userData.phoneNumber ?: ""
            address.value = userData.address ?: ""
            imageUrl.value = userData.profileImage ?: ""
        }
    }

    val pickMedia =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
            if (uri != null) {
                // viewModel.upDateUserData(uri)
                //uploadImageToDatabase(uri = uri) {
                //  imageUri.value = uri}
                viewModel.upLoadUserProfileImage(uri)
                imageUri.value = uri
            }
        }

    if (upDateScreenState.value.userData != null) {
        Toast.makeText(context, upDateScreenState.value.userData, Toast.LENGTH_SHORT).show()
    } else if (upDateScreenState.value.errorMessage != null) {
        Toast.makeText(context, upDateScreenState.value.errorMessage, Toast.LENGTH_SHORT).show()
    } else if (upDateScreenState.value.isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }

    if (userProfileImageState.value.userData != null) {
        imageUrl.value = userProfileImageState.value.userData.toString()
    } else if (userProfileImageState.value.errorMessage != null) {
        Toast.makeText(context, userProfileImageState.value.errorMessage, Toast.LENGTH_SHORT).show()
    } else if (userProfileImageState.value.isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }

    if (profileScreenState.value.isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    } else if (profileScreenState.value.errorMessage != null) {
        Text(text = profileScreenState.value.errorMessage!!)

    } else if (profileScreenState.value.userData != null) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "ACCOUNT",
                            fontSize = 16.sp,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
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

                // is starting we don't have user image so we will show default image and
                // when user click on edit button then also user will be able to change image
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .align(Alignment.Start)
                    ) {
                        SubcomposeAsyncImage(
                            model = if (isEdting.value) imageUri.value else imageUrl.value,
                            contentDescription = "Profile Picture",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                                .border(
                                    2.dp,
                                    color = colorResource(id = R.color.teal_700),
                                    shape = CircleShape
                                )
                        ) {
                            when (painter.state) {
                                is AsyncImagePainter.State.Loading -> CircularProgressIndicator()
                                is AsyncImagePainter.State.Error -> Icon(
                                    Icons.Default.Person,
                                    contentDescription = null
                                )
                                else -> SubcomposeAsyncImageContent()
                            }
                        }

                        if (isEdting.value) {
                            IconButton(
                                onClick = {
                                    pickMedia.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                modifier = Modifier
                                    .size(40.dp)
                                    .align(Alignment.BottomEnd)
                                    .background(MaterialTheme.colorScheme.primary, CircleShape)
                            ) {
                                Icon(
                                    Icons.Default.Add,
                                    contentDescription = "Change Picture",
                                    tint = Color.White
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.size(16.dp))

                    // First Name & Last Name Row
                    Row {
                        OutlinedTextField(
                            value = firstName.value,
                            modifier = Modifier.weight(1f),
                            readOnly = if (isEdting.value) false else true,
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = colorResource(id = R.color.teal_700),
                                focusedBorderColor = colorResource(id = R.color.teal_700)
                            ),
                            shape = RoundedCornerShape(10.dp),
                            onValueChange = {
                                firstName.value = it
                            },
                            label = { Text(text = "First Name") }
                        )
                        Spacer(modifier = Modifier.size(16.dp))

                        OutlinedTextField(
                            value = lastName.value,
                            modifier = Modifier.weight(1f),
                            readOnly = if (isEdting.value) false else true,
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = colorResource(id = R.color.teal_700),
                                focusedBorderColor = colorResource(id = R.color.teal_700)
                            ),
                            onValueChange = {
                                lastName.value = it
                            },
                            shape = RoundedCornerShape(10.dp),
                            label = { Text(text = "Last Name") }
                        )
                    }

                    Spacer(modifier = Modifier.size(16.dp))

                    // Email
                    OutlinedTextField(
                        value = email.value,
                        modifier = Modifier.fillMaxWidth(),
                        readOnly = if (isEdting.value) false else true,
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = colorResource(id = R.color.teal_700),
                            focusedBorderColor = colorResource(id = R.color.teal_700)
                        ),
                        shape = RoundedCornerShape(10.dp),
                        onValueChange = {
                            email.value = it
                        },
                        label = { Text(text = "Email") }
                    )

                    Spacer(modifier = Modifier.size(16.dp))

                    // Phone Number
                    OutlinedTextField(
                        value = phoneNumber.value,
                        modifier = Modifier.fillMaxWidth(),
                        readOnly = if (isEdting.value) false else true,
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = colorResource(id = R.color.teal_700),
                            focusedBorderColor = colorResource(id = R.color.teal_700)
                        ),
                        shape = RoundedCornerShape(10.dp),
                        onValueChange = {
                            phoneNumber.value = it
                        },
                        label = { Text(text = "Phone Number") }
                    )

                    Spacer(modifier = Modifier.size(16.dp))

                    // Address
                    OutlinedTextField(
                        value = address.value,
                        modifier = Modifier.fillMaxWidth(),
                        onValueChange = {
                            address.value = it
                        },
                        readOnly = if (isEdting.value) false else true,
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = colorResource(id = R.color.teal_700),
                            focusedBorderColor = colorResource(id = R.color.teal_700)
                        ),
                        label = { Text(text = "Address") }
                    )

                    Spacer(modifier = Modifier.size(16.dp))

                    // Log Out Button
                    OutlinedButton(
                        onClick = {
                            showDialog.value = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(colorResource(id = R.color.teal_700))
                    ) {
                        Text(text = "Log Out")
                    }

                    if (showDialog.value) {
                        LogOutAlertDialog(
                            onDismiss = {
                                showDialog.value = false
                            },
                            onConfirm = {
                                firebaseAuth.signOut()
                                navController.navigate(SubNavigation.LoginSignUpScreen)
                            }
                        )
                    }

                    Spacer(modifier = Modifier.size(16.dp))

                    // Edit / Save Button
                    if (isEdting.value == false) {
                        OutlinedButton(
                            onClick = {
                                isEdting.value = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(colorResource(id = R.color.teal_700))
                        ) {
                            Text(text = "Edit Profile")
                        }
                    } else {
                        OutlinedButton(
                            onClick = {
                                isEdting.value = false
                                val userData = UserData(
                                    firstName = firstName.value,
                                    lastName = lastName.value,
                                    email = email.value,
                                    password = "",
                                    phoneNumber = phoneNumber.value,
                                    address = address.value
                                )
//                                viewModel.upDateUserData(
//                                    uid = firebaseAuth.currentUser!!.uid,
//                                    userData = userData
//                                )



                                viewModel.upDateUserData(
                                    userDataParent = UserDataParent(
                                        nodeId = firebaseAuth.currentUser!!.uid,
                                        userData = UserData(firstName = "","")
                                )
                                )




                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(colorResource(id = R.color.teal_700))
                        ) {
                            Text(text = "Save Profile")
                        }
                    }
                }
            }
        }
    }
}