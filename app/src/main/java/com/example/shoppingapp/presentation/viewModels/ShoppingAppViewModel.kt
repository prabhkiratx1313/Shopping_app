//package com.example.shoppingapp.presentation.viewModels
//
//import android.net.Uri
//import android.support.v4.os.ResultReceiver
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import coil.compose.AsyncImagePainter
//import com.example.shoppingapp.common.HomeScreenState
//import com.example.shoppingapp.common.ResultState
//import com.example.shoppingapp.domain.models.CartDataModels
//import com.example.shoppingapp.domain.models.CategoryDataModels
//import com.example.shoppingapp.domain.models.ProductDataModels
//import com.example.shoppingapp.domain.models.UserData
//import com.example.shoppingapp.domain.models.UserDataParent
//import com.example.shoppingapp.domain.models.useCase.AddtoCartUseCase
//import com.example.shoppingapp.domain.models.useCase.AddtoFavUseCase
//import com.example.shoppingapp.domain.models.useCase.CreateUserUseCase
//import com.example.shoppingapp.domain.models.useCase.GetAllCategoryUseCase
//import com.example.shoppingapp.domain.models.useCase.GetAllFavUseCase
//import com.example.shoppingapp.domain.models.useCase.GetAllProductUseCase
//import com.example.shoppingapp.domain.models.useCase.GetAllSuggestedProductUseCase
//import com.example.shoppingapp.domain.models.useCase.GetBannerUseCase
//import com.example.shoppingapp.domain.models.useCase.GetCartUseCase
//import com.example.shoppingapp.domain.models.useCase.GetCategoryInLimit
//import com.example.shoppingapp.domain.models.useCase.GetCheckoutUseCase
//import com.example.shoppingapp.domain.models.useCase.GetProductById
//import com.example.shoppingapp.domain.models.useCase.GetProductsInLimitUseCase
//import com.example.shoppingapp.domain.models.useCase.GetSpecificCategoryItems
//import com.example.shoppingapp.domain.models.useCase.GetUserUseCase
//import com.example.shoppingapp.domain.models.useCase.LoginUserUseCase
//import com.example.shoppingapp.domain.models.useCase.UpDateUserDataUseCase
//import com.example.shoppingapp.domain.models.useCase.UserProfileImageUseCase
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.asStateFlow
//import kotlinx.coroutines.flow.combine
//import kotlinx.coroutines.launch
//import javax.inject.Inject
//
//
//class ShoppingAppViewModel @Inject constructor(
//
//    private val createUserUseCase: CreateUserUseCase,
//    private val loginUserUseCase: LoginUserUseCase,
//    private val getUserUseCase: GetUserUseCase,
//    private val upDateUserDataUseCase: UpDateUserDataUseCase,
//    private val userProfileImageUseCase: UserProfileImageUseCase,
//    private val getCategoryInLimit: GetCategoryInLimit,
//    private val getProductsInLimitUseCase: GetProductsInLimitUseCase,
//    private val addtoCartUseCase: AddtoCartUseCase,
//    private val getProductById: GetProductById,
//    private val addtoFavUseCase: AddtoFavUseCase,
//    private val getAllFavUseCase: GetAllFavUseCase,
//    private val getAllCategoryUseCase: GetAllCategoryUseCase,
//    private val getCheckoutUseCase: GetCheckoutUseCase,
//    private val getBannerUseCase: GetBannerUseCase,
//    private val getSpecificCategoryItems: GetSpecificCategoryItems,
//    private val getAllSuggestedProductUsecase: GetAllSuggestedProductUseCase,
//
//) : ViewModel()
//{
//    private val _signUpScreenState = MutableStateFlow(SignUpScreenState())
//    val signUpScreenState = _signUpScreenState.asStateFlow()
//
//    private val _loginScreenState = MutableStateFlow(LoginScreenState())
//    val loginScreenState = _loginScreenState.asStateFlow()
//
//
//    private val _profileScreenState = MutableStateFlow(ProfileScreenState())
//    val profileScreenState = _profileScreenState.asStateFlow()
//
//    private val _upDateScreenState = MutableStateFlow(UpDateScreenState())
//    val UpDateScreenState = _upDateScreenState.asStateFlow()
//
//    private val _userProfileImageState = MutableStateFlow(uploadUserProfileImageState())
//    val userProfileImageState = _userProfileImageState.asStateFlow()
//
//    private val _addToCartState = MutableStateFlow(AddtoCartState())
//    val addtoCartState = _addToCartState.asStateFlow()
//
//    private val _getProductByIdState = MutableStateFlow(GetProductByIdState())
//    val getProductByIdState = _getProductByIdState.asStateFlow()
//
//    private val _addToFavState = MutableStateFlow(AddToFavState())
//    val addToFavState = _addToFavState.asStateFlow()
//
//    private val _getAllFavState = MutableStateFlow(GetAllFavState())
//    val getAllFavState = _getAllFavState.asStateFlow()
//
//    private val _getAllProductState = MutableStateFlow(GetAllProductsState())
//    val getAllProductsState = _getAllProductState.asStateFlow()
//
//    private val _getCartState = MutableStateFlow(GetCartState())
//    val getCartState = _getCartState.asStateFlow()
//
//    private val _getAllCategoriesState = MutableStateFlow(GetAllCategoriesState())
//    val getAllCategoriesState = _getAllCategoriesState.asStateFlow()
//
//    private val _getCheckoutState = MutableStateFlow(GetCheckoutState())
//    val getCheckoutState = _getCheckoutState.asStateFlow()
//
//    private val _getSpecificCategoryItemState = MutableStateFlow(GetSpecificCategoryItemState())
//    val getSpecificCategoryItemState = _getSpecificCategoryItemState.asStateFlow()
//
//    private val _getAllSuggestedProductsState = MutableStateFlow(GetAllSuggestedProductsState())
//    val getAllSuggestedProductsState = _getAllSuggestedProductsState.asStateFlow()
//
//    private val _homeScreenState = MutableStateFlow(HomeScreenState())
//    val homeScreenState = _homeScreenState.asStateFlow()
//
//
//    fun getSpecificCategoryItems(categoryName : String){
//
//        viewModelScope.launch {
//            getSpecificCategoryItems.getSpecificCategoryItems(categoryName).collect{
//                when(it){
//                    is ResultState.Error -> {
//                        _getSpecificCategoryItemState.value = _getSpecificCategoryItemState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//
//                        )
//                    }
//
//                    is ResultState.Loading -> {
//                        _getSpecificCategoryItemState.value = _getSpecificCategoryItemState.value.copy(
//                            isLoading = true,
//
//                        )
//                    }
//
//                    is ResultState.Success -> {
//                        _getSpecificCategoryItemState.value = _getSpecificCategoryItemState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//            }
//        }
//    }
//
//    fun getCheckOut(productId : String){
//
//        viewModelScope.launch {
//
//            getCheckoutUseCase.getCheckoutUseCaset(productId).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _getCheckoutState.value = _getCheckoutState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _getCheckoutState.value = _getCheckoutState.value.copy(
//                            isLoading = true,
//
//                        )
//                    }
//                    is ResultState.Success ->{
//                        _getCheckoutState.value = _getCheckoutState.value.copy(
//                            isLoading = true,
//                            userData = it.data
//                            )
//                    }
//
//
//
//                }
//
//
//            }
//
//        }
//
//    }
//
//    fun getAllCategories(){
//        viewModelScope.launch {
//
//            getAllCategoryUseCase.getAllCategoryUseCase().collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _getAllCategoriesState.value = _getAllCategoriesState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _getAllCategoriesState.value = _getAllCategoriesState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _getAllCategoriesState.value = _getAllCategoriesState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//
//    }
//
//   // fun getCart missing error aa reha si
//
//    fun getAllProducts(){
//        viewModelScope.launch {
//
//            GetAllProductUseCase.getAllProduct().collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _getAllProductState.value = _getAllProductState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _getAllProductState.value = _getAllProductState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _getAllProductState.value = _getAllProductState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun getAllFav(){
//        viewModelScope.launch {
//
//            getAllFavUseCase.getAllFav().collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _getAllFavState.value = _getAllFavState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _getAllFavState.value = _getAllFavState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _getAllFavState.value = _getAllFavState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun addToFav(productDataModels: ProductDataModels){
//        viewModelScope.launch {
//
//            addtoFavUseCase.addtoFav(productDataModels).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _addToFavState.value = _addToFavState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _addToFavState.value = _addToFavState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _addToFavState.value = _addToFavState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun getProductById(productId: String){
//        viewModelScope.launch {
//
//            getProductById.getAProductById(productId).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _getProductByIdState.value = _getProductByIdState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _getProductByIdState.value = _getProductByIdState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _getProductByIdState.value = _getProductByIdState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun addToCart(cartDataModels: CartDataModels){
//        viewModelScope.launch {
//
//            addtoCartUseCase.addtoCart(cartDataModels).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _addToCartState.value = _addToCartState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _addToCartState.value = _addToCartState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _addToCartState.value = _addToCartState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//init {
//    loadHomeScreenData()
//}
//fun loadHomeScreenData(){
//
//    viewModelScope.launch {
//        combine(
//            getCategoryInLimit.getCategoryInLimited(),
//            getProductsInLimitUseCase.getProductsInLimit(),
//            getBannerUseCase.getBannerUseCase()
//        ){
//            categoriesResult , productResult , bannerResult ->
//            when{
//
//                categoriesResult is ResultState.Error ->{
//                    HomeScreenState(isLoading = false , errorMessage = categoriesResult.message)
//                }
//
//                productResult is ResultState.Error ->{
//                    HomeScreenState(isLoading = false , errorMessage = categoriesResult.message)
//                }
//
//                bannerResult is ResultState.Error ->{
//                    HomeScreenState(isLoading = false , errorMessage = categoriesResult.message)
//                }
//
//                categoriesResult is ResultState.Success && productResult is ResultState.Success && bannerResult is ResultState.Success ->{
//
//                    HomeScreenState(
//                        isLoading = false,
//                        categories = categoriesResult.data,
//                        products = productResult.data,
//                        banners = bannerResult.data
//                    )
//                }
//                else ->{
//                    HomeScreenState(isLoading = true)
//                }
//
//            }
//        }.collect{
//            state -> HomeScreenState.value= state
//        }
//
//    }
//}
//
//
//    fun upLoadUserProfileImage(uri: Uri){
//        viewModelScope.launch {
//
//            userProfileImageUseCase.userProfileImage(uri).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _userProfileImageState.value = _userProfileImageState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _userProfileImageState.value = _userProfileImageState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _userProfileImageState.value = _userProfileImageState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun upDateUserData(userDataParent: UserDataParent){
//        viewModelScope.launch {
//
//            upDateUserDataUseCase.upDateUserData( userDataParent = userDataParent).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _upDateScreenState.value = _upDateScreenState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _upDateScreenState.value = _upDateScreenState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _upDateScreenState.value = _upDateScreenState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun createUser(userData: UserData){
//        viewModelScope.launch {
//
//            createUserUseCase.createUser( userData).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _signUpScreenState.value = _signUpScreenState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _signUpScreenState.value = _signUpScreenState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _signUpScreenState.value = _signUpScreenState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun loginUser(userData: UserData){
//        viewModelScope.launch {
//
//            loginUserUseCase.loginUser( userData).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _loginScreenState.value = _loginScreenState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _loginScreenState.value = _loginScreenState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _loginScreenState.value = _loginScreenState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun getUserById(uid : String){
//        viewModelScope.launch {
//
//            getUserUseCase.getUserById( uid).collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _profileScreenState.value = _profileScreenState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _profileScreenState.value = _profileScreenState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _profileScreenState.value = _profileScreenState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//    fun getAllSuggestedProducts(){
//        viewModelScope.launch {
//
//            getAllSuggestedProductUsecase.getAllPSuggestedProducts().collect{
//                when(it){
//
//                    is ResultState.Error ->{
//                        _getAllSuggestedProductsState.value = _getAllSuggestedProductsState.value.copy(
//                            isLoading = false,
//                            errorMessage = it.message
//                        )
//                    }
//
//                    is ResultState.Loading ->{
//                        _getAllSuggestedProductsState.value = _getAllSuggestedProductsState.value.copy(
//                            isLoading = true,
//
//                            )
//                    }
//                    is ResultState.Success ->{
//                        _getAllSuggestedProductsState.value = _getAllSuggestedProductsState.value.copy(
//                            isLoading = false,
//                            userData = it.data
//                        )
//                    }
//
//
//                }
//
//
//            }
//
//        }
//    }
//
//
//
//
//
//
//
//
//}
//
//
//
//
//data class ProfileScreenState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : UserDataParent? = null
//)
//data class SignUpScreenState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : String? = null
//)
//data class LoginScreenState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : String? = null
//)
//data class UpDateScreenState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : String? = null
//)
//
//data class uploadUserProfileImageState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : String? = null
//)
//data class AddtoCartState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : String? = null
//)
//data class GetProductByIdState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : ProductDataModels? = null
//)
//data class AddToFavState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : String? = null
//)
//data class GetAllFavState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : List<ProductDataModels>? = emptyList()
//)
//
//data class GetAllProductsState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData : List<ProductDataModels>? = emptyList()
//)
//data class GetCartState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData :  List<CartDataModels>? = emptyList()
//)
//
//data class GetAllCategoriesState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData :  List<CategoryDataModels>? = emptyList()
//)
//data class GetCheckoutState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData :  ProductDataModels? = null
//)
//
//data class GetSpecificCategoryItemState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData :  List<ProductDataModels>? = emptyList()
//)
//
//data class GetAllSuggestedProductsState(
//    val isLoading: Boolean = false,
//    val errorMessage :String? = null,
//    val userData :  List<ProductDataModels>? = emptyList()
//)


package com.example.shoppingapp.presentation.viewModels

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppingapp.common.HomeScreenState
import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.domain.models.CategoryDataModels
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.models.UserData
import com.example.shoppingapp.domain.models.UserDataParent
import com.example.shoppingapp.domain.models.useCase.AddtoCartUseCase
import com.example.shoppingapp.domain.models.useCase.AddtoFavUseCase
import com.example.shoppingapp.domain.models.useCase.CreateUserUseCase
import com.example.shoppingapp.domain.models.useCase.GetAllCategoryUseCase
import com.example.shoppingapp.domain.models.useCase.GetAllFavUseCase
import com.example.shoppingapp.domain.models.useCase.GetAllProductUseCase
import com.example.shoppingapp.domain.models.useCase.GetAllSuggestedProductUseCase
import com.example.shoppingapp.domain.models.useCase.GetBannerUseCase
import com.example.shoppingapp.domain.models.useCase.GetCartUseCase
import com.example.shoppingapp.domain.models.useCase.GetCategoryInLimit
import com.example.shoppingapp.domain.models.useCase.GetCheckoutUseCase
import com.example.shoppingapp.domain.models.useCase.GetProductById
import com.example.shoppingapp.domain.models.useCase.GetProductsInLimitUseCase
import com.example.shoppingapp.domain.models.useCase.GetSpecificCategoryItems
import com.example.shoppingapp.domain.models.useCase.GetUserUseCase
import com.example.shoppingapp.domain.models.useCase.LoginUserUseCase
import com.example.shoppingapp.domain.models.useCase.UpDateUserDataUseCase
import com.example.shoppingapp.domain.models.useCase.UserProfileImageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShoppingAppViewModel @Inject constructor(
    private val createUserUseCase: CreateUserUseCase,
    private val loginUserUseCase: LoginUserUseCase,
    private val getUserUseCase: GetUserUseCase,
    private val upDateUserDataUseCase: UpDateUserDataUseCase,
    private val userProfileImageUseCase: UserProfileImageUseCase,
    private val getCategoryInLimit: GetCategoryInLimit,
    private val getProductsInLimitUseCase: GetProductsInLimitUseCase,
    private val getAllProductUseCase: GetAllProductUseCase,
    private val addtoCartUseCase: AddtoCartUseCase,
    private val getCartUseCase: GetCartUseCase,
    private val getProductById: GetProductById,
    private val addtoFavUseCase: AddtoFavUseCase,
    private val getAllFavUseCase: GetAllFavUseCase,
    private val getAllCategoryUseCase: GetAllCategoryUseCase,
    private val getCheckoutUseCase: GetCheckoutUseCase,
    private val getBannerUseCase: GetBannerUseCase,
    private val getSpecificCategoryItems: GetSpecificCategoryItems,
    private val getAllSuggestedProductUseCase: GetAllSuggestedProductUseCase,
) : ViewModel() {

    // ── State flows ───────────────────────────────────────────────────────────

    private val _signUpScreenState = MutableStateFlow(SignUpScreenState())
    val signUpScreenState = _signUpScreenState.asStateFlow()

    private val _loginScreenState = MutableStateFlow(LoginScreenState())
    val loginScreenState = _loginScreenState.asStateFlow()

    private val _profileScreenState = MutableStateFlow(ProfileScreenState())
    val profileScreenState = _profileScreenState.asStateFlow()

    private val _upDateScreenState = MutableStateFlow(UpDateScreenState())
    val upDateScreenState = _upDateScreenState.asStateFlow()

    private val _userProfileImageState = MutableStateFlow(UploadUserProfileImageState())
    val userProfileImageState = _userProfileImageState.asStateFlow()

    private val _addToCartState = MutableStateFlow(AddtoCartState())
    val addtoCartState = _addToCartState.asStateFlow()

    private val _getCartState = MutableStateFlow(GetCartState())
    val getCartState = _getCartState.asStateFlow()

    private val _getProductByIdState = MutableStateFlow(GetProductByIdState())
    val getProductByIdState = _getProductByIdState.asStateFlow()

    private val _addToFavState = MutableStateFlow(AddToFavState())
    val addToFavState = _addToFavState.asStateFlow()

    private val _getAllFavState = MutableStateFlow(GetAllFavState())
    val getAllFavState = _getAllFavState.asStateFlow()

    private val _getAllProductState = MutableStateFlow(GetAllProductsState())
    val getAllProductsState = _getAllProductState.asStateFlow()

    private val _getAllCategoriesState = MutableStateFlow(GetAllCategoriesState())
    val getAllCategoriesState = _getAllCategoriesState.asStateFlow()

    private val _getCheckoutState = MutableStateFlow(GetCheckoutState())
    val getCheckoutState = _getCheckoutState.asStateFlow()

    private val _getSpecificCategoryItemState = MutableStateFlow(GetSpecificCategoryItemState())
    val getSpecificCategoryItemState = _getSpecificCategoryItemState.asStateFlow()

    private val _getAllSuggestedProductsState = MutableStateFlow(GetAllSuggestedProductsState())
    val getAllSuggestedProductsState = _getAllSuggestedProductsState.asStateFlow()

    private val _homeScreenState = MutableStateFlow(HomeScreenState())
    val homeScreenState = _homeScreenState.asStateFlow()

    // ── Init ──────────────────────────────────────────────────────────────────

    init {
        loadHomeScreenData()
    }

    // ── Home Screen (combines categories + products + banners) ────────────────

    fun loadHomeScreenData() {
        viewModelScope.launch {
            combine(
                getCategoryInLimit.getCategoryInLimited(),
                getProductsInLimitUseCase.getProductsInLimit(),
                getBannerUseCase.getBannerUseCase()
            ) { categoriesResult, productResult, bannerResult ->
                when {
                    categoriesResult is ResultState.Error ->
                        HomeScreenState(isLoading = false, errorMessage = categoriesResult.message)

                    productResult is ResultState.Error ->
                        HomeScreenState(isLoading = false, errorMessage = productResult.message)

                    bannerResult is ResultState.Error ->
                        HomeScreenState(isLoading = false, errorMessage = bannerResult.message)

                    categoriesResult is ResultState.Success &&
                            productResult is ResultState.Success &&
                            bannerResult is ResultState.Success ->
                        HomeScreenState(
                            isLoading = false,
                            categories = categoriesResult.data,
                            products = productResult.data,
                            banners = bannerResult.data
                        )

                    else -> HomeScreenState(isLoading = true)
                }
            }.collect { state ->
                _homeScreenState.value = state
            }
        }
    }

    // ── Auth ──────────────────────────────────────────────────────────────────

    fun createUser(userData: UserData) {
        viewModelScope.launch {
            createUserUseCase.createUser(userData).collect {
                when (it) {
                    is ResultState.Loading -> _signUpScreenState.value =
                        _signUpScreenState.value.copy(isLoading = true, errorMessage = null, userData = null)

                    is ResultState.Success -> _signUpScreenState.value =
                        _signUpScreenState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _signUpScreenState.value =
                        _signUpScreenState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun loginUser(userData: UserData) {
        viewModelScope.launch {
            loginUserUseCase.loginUser(userData).collect {
                when (it) {
                    is ResultState.Loading -> _loginScreenState.value =
                        _loginScreenState.value.copy(isLoading = true, errorMessage = null, userData = null)

                    is ResultState.Success -> _loginScreenState.value =
                        _loginScreenState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _loginScreenState.value =
                        _loginScreenState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    // ── User Profile ──────────────────────────────────────────────────────────

    fun getUserById(uid: String) {
        viewModelScope.launch {
            getUserUseCase.getUserById(uid).collect {
                when (it) {
                    is ResultState.Loading -> _profileScreenState.value =
                        _profileScreenState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _profileScreenState.value =
                        _profileScreenState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _profileScreenState.value =
                        _profileScreenState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun upDateUserData(userDataParent: UserDataParent) {
        viewModelScope.launch {
            upDateUserDataUseCase.upDateUserData(userDataParent = userDataParent).collect {
                when (it) {
                    is ResultState.Loading -> _upDateScreenState.value =
                        _upDateScreenState.value.copy(isLoading = true, errorMessage = null, userData = null)

                    is ResultState.Success -> _upDateScreenState.value =
                        _upDateScreenState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _upDateScreenState.value =
                        _upDateScreenState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun upLoadUserProfileImage(uri: Uri) {
        viewModelScope.launch {
            userProfileImageUseCase.userProfileImage(uri).collect {
                when (it) {
                    is ResultState.Loading -> _userProfileImageState.value =
                        _userProfileImageState.value.copy(isLoading = true, errorMessage = null, userData = null)

                    is ResultState.Success -> _userProfileImageState.value =
                        _userProfileImageState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _userProfileImageState.value =
                        _userProfileImageState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    // ── Products ──────────────────────────────────────────────────────────────

    fun getAllProducts() {
        viewModelScope.launch {
            getAllProductUseCase.getAllProduct().collect {
                when (it) {
                    is ResultState.Loading -> _getAllProductState.value =
                        _getAllProductState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getAllProductState.value =
                        _getAllProductState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getAllProductState.value =
                        _getAllProductState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun getProductById(productId: String) {
        viewModelScope.launch {
            getProductById.getAProductById(productId).collect {
                when (it) {
                    is ResultState.Loading -> _getProductByIdState.value =
                        _getProductByIdState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getProductByIdState.value =
                        _getProductByIdState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getProductByIdState.value =
                        _getProductByIdState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun getAllSuggestedProducts() {
        viewModelScope.launch {
            getAllSuggestedProductUseCase.getAllPSuggestedProducts().collect {
                when (it) {
                    is ResultState.Loading -> _getAllSuggestedProductsState.value =
                        _getAllSuggestedProductsState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getAllSuggestedProductsState.value =
                        _getAllSuggestedProductsState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getAllSuggestedProductsState.value =
                        _getAllSuggestedProductsState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun getSpecificCategoryItems(categoryName: String) {
        viewModelScope.launch {
            getSpecificCategoryItems.getSpecificCategoryItems(categoryName).collect {
                when (it) {
                    is ResultState.Loading -> _getSpecificCategoryItemState.value =
                        _getSpecificCategoryItemState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getSpecificCategoryItemState.value =
                        _getSpecificCategoryItemState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getSpecificCategoryItemState.value =
                        _getSpecificCategoryItemState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun getCheckOut(productId: String) {
        viewModelScope.launch {
            getCheckoutUseCase.getCheckoutUseCaset(productId).collect {
                when (it) {
                    is ResultState.Loading -> _getCheckoutState.value =
                        _getCheckoutState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getCheckoutState.value =
                        _getCheckoutState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getCheckoutState.value =
                        _getCheckoutState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    // ── Categories ────────────────────────────────────────────────────────────

    fun getAllCategories() {
        viewModelScope.launch {
            getAllCategoryUseCase.getAllCategoryUseCase().collect {
                when (it) {
                    is ResultState.Loading -> _getAllCategoriesState.value =
                        _getAllCategoriesState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getAllCategoriesState.value =
                        _getAllCategoriesState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getAllCategoriesState.value =
                        _getAllCategoriesState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    // ── Cart ──────────────────────────────────────────────────────────────────

    fun addToCart(cartDataModels: CartDataModels) {
        viewModelScope.launch {
            addtoCartUseCase.addtoCart(cartDataModels).collect {
                when (it) {
                    is ResultState.Loading -> _addToCartState.value =
                        _addToCartState.value.copy(isLoading = true, errorMessage = null, userData = null)

                    is ResultState.Success -> _addToCartState.value =
                        _addToCartState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _addToCartState.value =
                        _addToCartState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun getCart() {
        viewModelScope.launch {
            getCartUseCase.getCart().collect {
                when (it) {
                    is ResultState.Loading -> _getCartState.value =
                        _getCartState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getCartState.value =
                        _getCartState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getCartState.value =
                        _getCartState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    // ── Favourites ────────────────────────────────────────────────────────────

    fun addToFav(productDataModels: ProductDataModels) {
        viewModelScope.launch {
            addtoFavUseCase.addtoFav(productDataModels).collect {
                when (it) {
                    is ResultState.Loading -> _addToFavState.value =
                        _addToFavState.value.copy(isLoading = true, errorMessage = null, userData = null)

                    is ResultState.Success -> _addToFavState.value =
                        _addToFavState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _addToFavState.value =
                        _addToFavState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }

    fun getAllFav() {
        viewModelScope.launch {
            getAllFavUseCase.getAllFav().collect {
                when (it) {
                    is ResultState.Loading -> _getAllFavState.value =
                        _getAllFavState.value.copy(isLoading = true, errorMessage = null)

                    is ResultState.Success -> _getAllFavState.value =
                        _getAllFavState.value.copy(isLoading = false, userData = it.data)

                    is ResultState.Error -> _getAllFavState.value =
                        _getAllFavState.value.copy(isLoading = false, errorMessage = it.message)
                }
            }
        }
    }
}

// ── State Classes ─────────────────────────────────────────────────────────────

data class ProfileScreenState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: UserDataParent? = null
)

data class SignUpScreenState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: String? = null
)

data class LoginScreenState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: String? = null
)

data class UpDateScreenState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: String? = null
)

data class UploadUserProfileImageState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: String? = null
)

data class AddtoCartState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: String? = null
)

data class GetCartState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: List<CartDataModels>? = emptyList()
)

data class GetProductByIdState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: ProductDataModels? = null
)

data class AddToFavState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: String? = null
)

data class GetAllFavState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: List<ProductDataModels>? = emptyList()
)

data class GetAllProductsState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: List<ProductDataModels>? = emptyList()
)

data class GetAllCategoriesState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: List<CategoryDataModels>? = emptyList()
)

data class GetCheckoutState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: ProductDataModels? = null
)

data class GetSpecificCategoryItemState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: List<ProductDataModels>? = emptyList()
)

data class GetAllSuggestedProductsState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val userData: List<ProductDataModels>? = emptyList()
)