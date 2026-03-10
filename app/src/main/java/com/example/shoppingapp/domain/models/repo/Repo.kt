package com.example.shoppingapp.domain.models.repo

import android.net.Uri
import androidx.compose.ui.platform.AndroidUiDispatcher
import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.BannerDataModule
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.domain.models.CategoryDataModels
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.models.UserData
import com.example.shoppingapp.domain.models.UserDataParent
import kotlinx.coroutines.flow.Flow

interface Repo {
    fun registerUseWithEmailAndPassword(userData: UserData) : Flow<ResultState<String>>
    fun loginUserWithEmailAndPassword(userData: UserData) :Flow<ResultState<String>>
    fun getuserById(uid : String) : Flow<ResultState<UserDataParent>>
    fun upDateUserData(userDataParent: UserDataParent) :Flow<ResultState<String>>
    fun userProfileImage(uri: Uri) :Flow<ResultState<String>>
    fun getCategoriesInLimited(): Flow<ResultState<List<CategoryDataModels>>>
    fun getProductInLimited() :Flow<ResultState<List<ProductDataModels>>>
    fun getAllProducts() : Flow<ResultState<List<ProductDataModels>>>
    fun getProductById(productId : String): Flow<ResultState<ProductDataModels>>
    fun addToCart(cartDataModels: CartDataModels): Flow<ResultState<String>>
    fun addToFav(productDataModels: ProductDataModels):Flow<ResultState<String>>
    fun getAllFav(): Flow<ResultState<List<ProductDataModels>>>
    fun getCart(): Flow<ResultState<List<CartDataModels >>>
    fun getAllCategories() :Flow<ResultState<List<CategoryDataModels>>>
    fun getCheckout(productId: String): Flow<ResultState<ProductDataModels>>
    fun getBnner() :Flow<ResultState<List<BannerDataModule>>>
    fun getSpecificCategoryItems(categoryName :String): Flow<ResultState<List<ProductDataModels>>>
    fun getAllSuggestedProducts(): Flow<ResultState<List<ProductDataModels>>>



}