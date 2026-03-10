//package com.example.shoppingapp.data.repo
//
//
//import android.content.Context
//import android.net.Uri
//import com.example.shoppingapp.common.ResultState
//import com.example.shoppingapp.domain.models.BannerDataModule
//import com.example.shoppingapp.domain.models.CartDataModels
//import com.example.shoppingapp.domain.models.CategoryDataModels
//import com.example.shoppingapp.domain.models.ProductDataModels
//import com.example.shoppingapp.domain.models.UserData
//import com.example.shoppingapp.domain.models.UserDataParent
//import com.example.shoppingapp.domain.models.repo.Repo
//import com.google.firebase.auth.FirebaseAuth
//import dagger.hilt.android.qualifiers.ApplicationContext
//import io.github.jan.supabase.SupabaseClient
//import io.github.jan.supabase.postgrest.postgrest
//import io.github.jan.supabase.postgrest.query.Columns
//import io.github.jan.supabase.storage.storage
//import kotlinx.coroutines.channels.awaitClose
//import kotlinx.coroutines.flow.Flow
//import kotlinx.coroutines.flow.callbackFlow
//import kotlinx.coroutines.flow.catch
//import kotlinx.coroutines.flow.flow
//import kotlinx.coroutines.launch
//import kotlinx.serialization.Serializable
//import javax.inject.Inject
//
//// ── Serializable wrappers ─────────────────────────────────────────────────────
//
//@Serializable
//data class UserDataSupabase(
//    val id: String = "",
//    val firstName: String = "",
//    val lastName: String = "",
//    val email: String = "",
//    val password: String = "",
//    val phoneNumber: String = "",
//    val address: String = "",
//    val profileImage: String = ""
//)
//
//@Serializable
//data class ProductDataSupabase(
//    val productId: String = "",
//    val name: String = "",
//    val description: String = "",
//    val price: String = "",
//    val finalPrice: String = "",
//    val category: String = "",
//    val image: String = "",
//    val date: Long = 0L,
//    val createBy: String = "",
//    val quantity: String = "",
//    val availableUnits: Int = 0
//)
//
//@Serializable
//data class CategoryDataSupabase(
//    val name: String = "",
//    val date: Long = 0L,
//    val createBy: String = "",
//    val categoryImage: String = ""
//)
//
//@Serializable
//data class BannerDataSupabase(
//    val name: String = "",
//    val image: String = "",
//    val date: Long = 0L
//)
//
//@Serializable
//data class CartDataSupabase(
//    val cartId: String = "",
//    val productId: String = "",
//    val userId: String = "",
//    val name: String = "",
//    val image: String = "",
//    val price: String = "",
//    val quantity: String = "",
//    val description: String = "",
//    val category: String = ""
//)
//
//@Serializable
//data class FavDataSupabase(
//    val favId: String = "",
//    val productId: String = "",
//    val userId: String = "",
//    val name: String = "",
//    val description: String = "",
//    val price: String = "",
//    val finalPrice: String = "",
//    val category: String = "",
//    val image: String = "",
//    val date: Long = 0L,
//    val createBy: String = "",
//    val quantity: String = "",
//    val availableUnits: Int = 0
//)
//
//// ── RepoImpl ──────────────────────────────────────────────────────────────────
//
//class RepoImpl @Inject constructor(
//    val firebaseAuth: FirebaseAuth,
//    val supabaseClient: SupabaseClient,
//    @ApplicationContext val context: Context
//) : Repo {
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // AUTH
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun registerUseWithEmailAndPassword(userData: UserData): Flow<ResultState<String>> =
//        callbackFlow {
//            trySend(ResultState.Loading)
//            firebaseAuth.createUserWithEmailAndPassword(userData.email, userData.password)
//                .addOnCompleteListener { task ->
//                    if (task.isSuccessful) {
//                        val uid = firebaseAuth.currentUser?.uid ?: ""
//
//                        kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.IO).launch {
//                            supabaseClient.postgrest["users"].insert(
//                                UserDataSupabase(
//                                    id = uid,
//                                    firstName = userData.firstName,
//                                    lastName = userData.lastName,
//                                    email = userData.email,
//                                    password = userData.password,
//                                    phoneNumber = userData.phoneNumber,
//                                    address = userData.address,
//                                    profileImage = userData.profileImage
//                                )
//                            )
//                        }
//
//                        trySend(ResultState.Success("User Registered Successfully"))
//                    } else {
//                        trySend(
//                            ResultState.Error(
//                                task.exception?.localizedMessage ?: "Registration failed"
//                            )
//                        )
//                    }
//                }
//            awaitClose { close() }
//        }
//
//    override fun loginUserWithEmailAndPassword(userData: UserData): Flow<ResultState<String>> =
//        callbackFlow {
//            trySend(ResultState.Loading)
//            firebaseAuth.signInWithEmailAndPassword(userData.email, userData.password)
//                .addOnCompleteListener { task ->
//                    if (task.isSuccessful) {
//                        trySend(ResultState.Success("Login Successful"))
//                    } else {
//                        trySend(
//                            ResultState.Error(
//                                task.exception?.localizedMessage ?: "Login failed"
//                            )
//                        )
//                    }
//                }
//            awaitClose { close() }
//        }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // USER
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun getuserById(uid: String): Flow<ResultState<UserDataParent>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["users"]
//            .select(Columns.ALL) {
//                eq("id", uid)           // ✅ filter{} removed
//            }
//            .decodeSingle<UserDataSupabase>()
//
//        val userData = UserData(
//            firstName = result.firstName,
//            lastName = result.lastName,
//            email = result.email,
//            password = result.password,
//            phoneNumber = result.phoneNumber,
//            address = result.address,
//            profileImage = result.profileImage
//        )
//
//        emit(ResultState.Success(UserDataParent(nodeId = result.id, userData = userData)))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get user"))
//    }
//
//    override fun upDateUserData(userDataParent: UserDataParent): Flow<ResultState<String>> = flow {
//        emit(ResultState.Loading)
//
//        supabaseClient.postgrest["users"]
//            .update(
//                {
//                    set("firstName", userDataParent.userData.firstName)
//                    set("lastName", userDataParent.userData.lastName)
//                    set("email", userDataParent.userData.email)
//                    set("phoneNumber", userDataParent.userData.phoneNumber)
//                    set("address", userDataParent.userData.address)
//                    set("profileImage", userDataParent.userData.profileImage)
//                }
//            ) {
//                eq("id", userDataParent.nodeId)     // ✅ filter{} removed
//            }
//
//        emit(ResultState.Success("Profile updated successfully"))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to update user"))
//    }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // SUPABASE STORAGE: Profile Image Upload
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun userProfileImage(uri: Uri): Flow<ResultState<String>> = flow {
//        emit(ResultState.Loading)
//
//        val uid = firebaseAuth.currentUser?.uid
//            ?: throw Exception("User not logged in")
//
//        val inputStream = context.contentResolver.openInputStream(uri)
//            ?: throw Exception("Cannot open image")
//        val imageBytes = inputStream.readBytes()
//        inputStream.close()
//
//        supabaseClient.storage["profile-images"].upload(
//            path = "$uid/profile.jpg",
//            data = imageBytes,
//            upsert = true
//        )
//
//        val publicUrl = supabaseClient.storage["profile-images"]
//            .publicUrl("$uid/profile.jpg")
//
//        supabaseClient.postgrest["users"]
//            .update({ set("profileImage", publicUrl) }) {
//                eq("id", uid)           // ✅ filter{} removed
//            }
//
//        emit(ResultState.Success(publicUrl))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Image upload failed"))
//    }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // CATEGORIES
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun getCategoriesInLimited(): Flow<ResultState<List<CategoryDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["categories"]
//            .select(Columns.ALL) {
//                limit(6)
//            }
//            .decodeList<CategoryDataSupabase>()
//
//        val categories = result.map {
//            CategoryDataModels(
//                name = it.name,
//                date = it.date,
//                createBy = it.createBy,
//                categoryImage = it.categoryImage
//            )
//        }
//
//        emit(ResultState.Success(categories))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get categories"))
//    }
//
//    override fun getAllCategories(): Flow<ResultState<List<CategoryDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["categories"]
//            .select(Columns.ALL)
//            .decodeList<CategoryDataSupabase>()
//
//        val categories = result.map {
//            CategoryDataModels(
//                name = it.name,
//                date = it.date,
//                createBy = it.createBy,
//                categoryImage = it.categoryImage
//            )
//        }
//
//        emit(ResultState.Success(categories))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get all categories"))
//    }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // PRODUCTS
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun getProductInLimited(): Flow<ResultState<List<ProductDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["products"]
//            .select(Columns.ALL) {
//                limit(10)
//            }
//            .decodeList<ProductDataSupabase>()
//
//        emit(ResultState.Success(result.toProductList()))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get products"))
//    }
//
//    override fun getAllProducts(): Flow<ResultState<List<ProductDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["products"]
//            .select(Columns.ALL)
//            .decodeList<ProductDataSupabase>()
//
//        emit(ResultState.Success(result.toProductList()))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get all products"))
//    }
//
//    override fun getProductById(productId: String): Flow<ResultState<ProductDataModels>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["products"]
//            .select(Columns.ALL) {
//                eq("productId", productId)      // ✅ filter{} removed
//            }
//            .decodeSingle<ProductDataSupabase>()
//
//        emit(ResultState.Success(result.toProduct()))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get product"))
//    }
//
//    override fun getSpecificCategoryItems(categoryName: String): Flow<ResultState<List<ProductDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["products"]
//            .select(Columns.ALL) {
//                eq("category", categoryName)    // ✅ filter{} removed
//            }
//            .decodeList<ProductDataSupabase>()
//
//        emit(ResultState.Success(result.toProductList()))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get category items"))
//    }
//
//    override fun getAllSuggestedProducts(): Flow<ResultState<List<ProductDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["products"]
//            .select(Columns.ALL) {
//                limit(20)
//            }
//            .decodeList<ProductDataSupabase>()
//
//        emit(ResultState.Success(result.toProductList()))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get suggested products"))
//    }
//
//    override fun getCheckout(productId: String): Flow<ResultState<ProductDataModels>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["products"]
//            .select(Columns.ALL) {
//                eq("productId", productId)      // ✅ filter{} removed
//            }
//            .decodeSingle<ProductDataSupabase>()
//
//        emit(ResultState.Success(result.toProduct()))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get checkout product"))
//    }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // CART
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun addToCart(cartDataModels: CartDataModels): Flow<ResultState<String>> = flow {
//        emit(ResultState.Loading)
//
//        val uid = firebaseAuth.currentUser?.uid
//            ?: throw Exception("User not logged in")
//
//        supabaseClient.postgrest["cart"].insert(
//            CartDataSupabase(
//                cartId = cartDataModels.cartId.ifEmpty {
//                    java.util.UUID.randomUUID().toString()
//                },
//                productId = cartDataModels.productId,
//                userId = uid,
//                name = cartDataModels.name,
//                image = cartDataModels.image,
//                price = cartDataModels.price,
//                quantity = cartDataModels.quantity,
//                description = cartDataModels.description,
//                category = cartDataModels.category
//            )
//        )
//
//        emit(ResultState.Success("Added to cart successfully"))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to add to cart"))
//    }
//
//    override fun getCart(): Flow<ResultState<List<CartDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val uid = firebaseAuth.currentUser?.uid
//            ?: throw Exception("User not logged in")
//
//        val result = supabaseClient.postgrest["cart"]
//            .select(Columns.ALL) {
//                eq("userId", uid)               // ✅ filter{} removed
//            }
//            .decodeList<CartDataSupabase>()
//
//        val cartItems = result.map {
//            CartDataModels(
//                cartId = it.cartId,
//                productId = it.productId,
//                name = it.name,
//                image = it.image,
//                price = it.price,
//                quantity = it.quantity,
//                description = it.description,
//                category = it.category
//            )
//        }
//
//        emit(ResultState.Success(cartItems))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get cart"))
//    }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // FAVOURITES
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun addToFav(productDataModels: ProductDataModels): Flow<ResultState<String>> = flow {
//        emit(ResultState.Loading)
//
//        val uid = firebaseAuth.currentUser?.uid
//            ?: throw Exception("User not logged in")
//
//        supabaseClient.postgrest["favourites"].insert(
//            FavDataSupabase(
//                favId = java.util.UUID.randomUUID().toString(),
//                productId = productDataModels.productId,
//                userId = uid,
//                name = productDataModels.name,
//                description = productDataModels.description,
//                price = productDataModels.price,
//                finalPrice = productDataModels.finalPrice,
//                category = productDataModels.category,
//                image = productDataModels.image,
//                date = productDataModels.date,
//                createBy = productDataModels.createBy,
//                quantity = productDataModels.quantity,
//                availableUnits = productDataModels.availableUnits
//            )
//        )
//
//        emit(ResultState.Success("Added to favourites successfully"))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to add to favourites"))
//    }
//
//    override fun getAllFav(): Flow<ResultState<List<ProductDataModels>>> = flow {
//        emit(ResultState.Loading)
//
//        val uid = firebaseAuth.currentUser?.uid
//            ?: throw Exception("User not logged in")
//
//        val result = supabaseClient.postgrest["favourites"]
//            .select(Columns.ALL) {
//                eq("userId", uid)               // ✅ filter{} removed
//            }
//            .decodeList<FavDataSupabase>()
//
//        val favProducts = result.map {
//            ProductDataModels(
//                productId = it.productId,
//                name = it.name,
//                description = it.description,
//                price = it.price,
//                finalPrice = it.finalPrice,
//                category = it.category,
//                image = it.image,
//                date = it.date,
//                createBy = it.createBy,
//                quantity = it.quantity,
//                availableUnits = it.availableUnits
//            )
//        }
//
//        emit(ResultState.Success(favProducts))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get favourites"))
//    }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // BANNERS
//    // ─────────────────────────────────────────────────────────────────────────
//
//    override fun getBnner(): Flow<ResultState<List<BannerDataModule>>> = flow {
//        emit(ResultState.Loading)
//
//        val result = supabaseClient.postgrest["banners"]
//            .select(Columns.ALL)
//            .decodeList<BannerDataSupabase>()
//
//        val banners = result.map {
//            BannerDataModule(
//                name = it.name,
//                image = it.image,
//                date = it.date
//            )
//        }
//
//        emit(ResultState.Success(banners))
//
//    }.catch { e ->
//        emit(ResultState.Error(e.message ?: "Failed to get banners"))
//    }
//
//    // ─────────────────────────────────────────────────────────────────────────
//    // EXTENSION HELPERS
//    // ─────────────────────────────────────────────────────────────────────────
//
//    private fun ProductDataSupabase.toProduct() = ProductDataModels(
//        productId = productId,
//        name = name,
//        description = description,
//        price = price,
//        finalPrice = finalPrice,
//        category = category,
//        image = image,
//        date = date,
//        createBy = createBy,
//        quantity = quantity,
//        availableUnits = availableUnits
//    )
//
//    private fun List<ProductDataSupabase>.toProductList() = map { it.toProduct() }
//}
package com.example.shoppingapp.data.repo

import android.content.Context
import android.net.Uri
import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.BannerDataModule
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.domain.models.CategoryDataModels
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.models.UserData
import com.example.shoppingapp.domain.models.UserDataParent
import com.example.shoppingapp.domain.models.repo.Repo
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.qualifiers.ApplicationContext
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.storage.storage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import javax.inject.Inject

// ── Serializable wrappers ─────────────────────────────────────────────────────

@Serializable
data class UserDataSupabase(
    val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val password: String = "",
    val phoneNumber: String = "",
    val address: String = "",
    val profileImage: String = ""
)

@Serializable
data class ProductDataSupabase(
    val productId: String = "",
    val name: String = "",
    val description: String = "",
    val price: String = "",
    val finalPrice: String = "",
    val category: String = "",
    val image: String = "",
    val date: Long = 0L,
    val createBy: String = "",
    val quantity: String = "",
    val availableUnits: Int = 0
)

@Serializable
data class CategoryDataSupabase(
    val name: String = "",
    val date: Long = 0L,
    val createBy: String = "",
    val categoryImage: String = ""
)

@Serializable
data class BannerDataSupabase(
    val name: String = "",
    val image: String = "",
    val date: Long = 0L
)

@Serializable
data class CartDataSupabase(
    val cartId: String = "",
    val productId: String = "",
    val userId: String = "",
    val name: String = "",
    val image: String = "",
    val price: String = "",
    val quantity: String = "",
    val description: String = "",
    val category: String = ""
)

@Serializable
data class FavDataSupabase(
    val favId: String = "",
    val productId: String = "",
    val userId: String = "",
    val name: String = "",
    val description: String = "",
    val price: String = "",
    val finalPrice: String = "",
    val category: String = "",
    val image: String = "",
    val date: Long = 0L,
    val createBy: String = "",
    val quantity: String = "",
    val availableUnits: Int = 0
)

// ── RepoImpl ──────────────────────────────────────────────────────────────────

class RepoImpl @Inject constructor(
    val firebaseAuth: FirebaseAuth,
    val supabaseClient: SupabaseClient,
    @ApplicationContext val context: Context
) : Repo {

    // ─────────────────────────────────────────────────────────────────────────
    // AUTH
    // ─────────────────────────────────────────────────────────────────────────

    override fun registerUseWithEmailAndPassword(userData: UserData): Flow<ResultState<String>> =
        callbackFlow {
            trySend(ResultState.Loading)
            firebaseAuth.createUserWithEmailAndPassword(userData.email, userData.password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val uid = firebaseAuth.currentUser?.uid ?: ""

                        kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.IO).launch {
                            supabaseClient.postgrest["users"].insert(
                                UserDataSupabase(
                                    id = uid,
                                    firstName = userData.firstName,
                                    lastName = userData.lastName,
                                    email = userData.email,
                                    password = userData.password,
                                    phoneNumber = userData.phoneNumber,
                                    address = userData.address,
                                    profileImage = userData.profileImage
                                )
                            )
                        }

                        trySend(ResultState.Success("User Registered Successfully"))
                    } else {
                        trySend(
                            ResultState.Error(
                                task.exception?.localizedMessage ?: "Registration failed"
                            )
                        )
                    }
                }
            awaitClose { close() }
        }

    override fun loginUserWithEmailAndPassword(userData: UserData): Flow<ResultState<String>> =
        callbackFlow {
            trySend(ResultState.Loading)
            firebaseAuth.signInWithEmailAndPassword(userData.email, userData.password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        trySend(ResultState.Success("Login Successful"))
                    } else {
                        trySend(
                            ResultState.Error(
                                task.exception?.localizedMessage ?: "Login failed"
                            )
                        )
                    }
                }
            awaitClose { close() }
        }

    // ─────────────────────────────────────────────────────────────────────────
    // USER
    // ─────────────────────────────────────────────────────────────────────────

    override fun getuserById(uid: String): Flow<ResultState<UserDataParent>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["users"]
            .select(Columns.ALL) {
                filter { eq("id", uid) }
            }
            .decodeSingle<UserDataSupabase>()

        val userData = UserData(
            firstName = result.firstName,
            lastName = result.lastName,
            email = result.email,
            password = result.password,
            phoneNumber = result.phoneNumber,
            address = result.address,
            profileImage = result.profileImage
        )

        emit(ResultState.Success(UserDataParent(nodeId = result.id, userData = userData)))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get user"))
    }

    override fun upDateUserData(userDataParent: UserDataParent): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)

        supabaseClient.postgrest["users"]
            .update(
                {
                    set("firstName", userDataParent.userData.firstName)
                    set("lastName", userDataParent.userData.lastName)
                    set("email", userDataParent.userData.email)
                    set("phoneNumber", userDataParent.userData.phoneNumber)
                    set("address", userDataParent.userData.address)
                    set("profileImage", userDataParent.userData.profileImage)
                }
            ) {
                filter { eq("id", userDataParent.nodeId) }
            }

        emit(ResultState.Success("Profile updated successfully"))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to update user"))
    }

    // ─────────────────────────────────────────────────────────────────────────
    // SUPABASE STORAGE: Profile Image Upload
    // ─────────────────────────────────────────────────────────────────────────

    override fun userProfileImage(uri: Uri): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)

        val uid = firebaseAuth.currentUser?.uid
            ?: throw Exception("User not logged in")

        val inputStream = context.contentResolver.openInputStream(uri)
            ?: throw Exception("Cannot open image")
        val imageBytes = inputStream.readBytes()
        inputStream.close()

        supabaseClient.storage["profile-images"].upload(
            path = "$uid/profile.jpg",
            data = imageBytes
        ) {
            upsert = true
        }

        val publicUrl = supabaseClient.storage["profile-images"]
            .publicUrl("$uid/profile.jpg")

        supabaseClient.postgrest["users"]
            .update({ set("profileImage", publicUrl) }) {
                filter { eq("id", uid) }
            }

        emit(ResultState.Success(publicUrl))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Image upload failed"))
    }

    // ─────────────────────────────────────────────────────────────────────────
    // CATEGORIES
    // ─────────────────────────────────────────────────────────────────────────

    override fun getCategoriesInLimited(): Flow<ResultState<List<CategoryDataModels>>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["categories"]
            .select(Columns.ALL) {
                limit(6)
            }
            .decodeList<CategoryDataSupabase>()

        val categories = result.map {
            CategoryDataModels(
                name = it.name,
                date = it.date,
                createBy = it.createBy,
                categoryImage = it.categoryImage
            )
        }

        emit(ResultState.Success(categories))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get categories"))
    }

    override fun getAllCategories(): Flow<ResultState<List<CategoryDataModels>>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["categories"]
            .select(Columns.ALL)
            .decodeList<CategoryDataSupabase>()

        val categories = result.map {
            CategoryDataModels(
                name = it.name,
                date = it.date,
                createBy = it.createBy,
                categoryImage = it.categoryImage
            )
        }

        emit(ResultState.Success(categories))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get all categories"))
    }

    // ─────────────────────────────────────────────────────────────────────────
    // PRODUCTS
    // ─────────────────────────────────────────────────────────────────────────

    override fun getProductInLimited(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["products"]
            .select(Columns.ALL) {
                limit(10)
            }
            .decodeList<ProductDataSupabase>()

        emit(ResultState.Success(result.toProductList()))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get products"))
    }

    override fun getAllProducts(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["products"]
            .select(Columns.ALL)
            .decodeList<ProductDataSupabase>()

        emit(ResultState.Success(result.toProductList()))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get all products"))
    }

    override fun getProductById(productId: String): Flow<ResultState<ProductDataModels>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["products"]
            .select(Columns.ALL) {
                filter { eq("productId", productId) }
            }
            .decodeSingle<ProductDataSupabase>()

        emit(ResultState.Success(result.toProduct()))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get product"))
    }

    override fun getSpecificCategoryItems(categoryName: String): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["products"]
            .select(Columns.ALL) {
                filter { eq("category", categoryName) }
            }
            .decodeList<ProductDataSupabase>()

        emit(ResultState.Success(result.toProductList()))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get category items"))
    }

    override fun getAllSuggestedProducts(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["products"]
            .select(Columns.ALL) {
                limit(20)
            }
            .decodeList<ProductDataSupabase>()

        emit(ResultState.Success(result.toProductList()))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get suggested products"))
    }

    override fun getCheckout(productId: String): Flow<ResultState<ProductDataModels>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["products"]
            .select(Columns.ALL) {
                filter { eq("productId", productId) }
            }
            .decodeSingle<ProductDataSupabase>()

        emit(ResultState.Success(result.toProduct()))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get checkout product"))
    }

    // ─────────────────────────────────────────────────────────────────────────
    // CART
    // ─────────────────────────────────────────────────────────────────────────

    override fun addToCart(cartDataModels: CartDataModels): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)

        val uid = firebaseAuth.currentUser?.uid
            ?: throw Exception("User not logged in")

        supabaseClient.postgrest["cart"].insert(
            CartDataSupabase(
                cartId = cartDataModels.cartId.ifEmpty {
                    java.util.UUID.randomUUID().toString()
                },
                productId = cartDataModels.productId,
                userId = uid,
                name = cartDataModels.name,
                image = cartDataModels.image,
                price = cartDataModels.price,
                quantity = cartDataModels.quantity,
                description = cartDataModels.description,
                category = cartDataModels.category
            )
        )

        emit(ResultState.Success("Added to cart successfully"))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to add to cart"))
    }

    override fun getCart(): Flow<ResultState<List<CartDataModels>>> = flow {
        emit(ResultState.Loading)

        val uid = firebaseAuth.currentUser?.uid
            ?: throw Exception("User not logged in")

        val result = supabaseClient.postgrest["cart"]
            .select(Columns.ALL) {
                filter { eq("userId", uid) }
            }
            .decodeList<CartDataSupabase>()

        val cartItems = result.map {
            CartDataModels(
                cartId = it.cartId,
                productId = it.productId,
                name = it.name,
                image = it.image,
                price = it.price,
                quantity = it.quantity,
                description = it.description,
                category = it.category
            )
        }

        emit(ResultState.Success(cartItems))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get cart"))
    }

    // ─────────────────────────────────────────────────────────────────────────
    // FAVOURITES
    // ─────────────────────────────────────────────────────────────────────────

    override fun addToFav(productDataModels: ProductDataModels): Flow<ResultState<String>> = flow {
        emit(ResultState.Loading)

        val uid = firebaseAuth.currentUser?.uid
            ?: throw Exception("User not logged in")

        supabaseClient.postgrest["favourites"].insert(
            FavDataSupabase(
                favId = java.util.UUID.randomUUID().toString(),
                productId = productDataModels.productId,
                userId = uid,
                name = productDataModels.name,
                description = productDataModels.description,
                price = productDataModels.price,
                finalPrice = productDataModels.finalPrice,
                category = productDataModels.category,
                image = productDataModels.image,
                date = productDataModels.date,
                createBy = productDataModels.createBy,
                quantity = productDataModels.quantity,
                availableUnits = productDataModels.availableUnits
            )
        )

        emit(ResultState.Success("Added to favourites successfully"))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to add to favourites"))
    }

    override fun getAllFav(): Flow<ResultState<List<ProductDataModels>>> = flow {
        emit(ResultState.Loading)

        val uid = firebaseAuth.currentUser?.uid
            ?: throw Exception("User not logged in")

        val result = supabaseClient.postgrest["favourites"]
            .select(Columns.ALL) {
                filter { eq("userId", uid) }
            }
            .decodeList<FavDataSupabase>()

        val favProducts = result.map {
            ProductDataModels(
                productId = it.productId,
                name = it.name,
                description = it.description,
                price = it.price,
                finalPrice = it.finalPrice,
                category = it.category,
                image = it.image,
                date = it.date,
                createBy = it.createBy,
                quantity = it.quantity,
                availableUnits = it.availableUnits
            )
        }

        emit(ResultState.Success(favProducts))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get favourites"))
    }

    // ─────────────────────────────────────────────────────────────────────────
    // BANNERS
    // ─────────────────────────────────────────────────────────────────────────

    override fun getBnner(): Flow<ResultState<List<BannerDataModule>>> = flow {
        emit(ResultState.Loading)

        val result = supabaseClient.postgrest["banners"]
            .select(Columns.ALL)
            .decodeList<BannerDataSupabase>()

        val banners = result.map {
            BannerDataModule(
                name = it.name,
                image = it.image,
                date = it.date
            )
        }

        emit(ResultState.Success(banners))

    }.catch { e ->
        emit(ResultState.Error(e.message ?: "Failed to get banners"))
    }

    // ─────────────────────────────────────────────────────────────────────────
    // EXTENSION HELPERS
    // ─────────────────────────────────────────────────────────────────────────

    private fun ProductDataSupabase.toProduct() = ProductDataModels(
        productId = productId,
        name = name,
        description = description,
        price = price,
        finalPrice = finalPrice,
        category = category,
        image = image,
        date = date,
        createBy = createBy,
        quantity = quantity,
        availableUnits = availableUnits
    )

    private fun List<ProductDataSupabase>.toProductList() = map { it.toProduct() }
}