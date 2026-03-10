package com.example.shoppingapp.domain.models.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.models.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddtoFavUseCase  @Inject constructor(private val repo: Repo){

    fun addtoFav(productDataModels: ProductDataModels) : Flow<ResultState<String>> {
        return  repo.addToFav(productDataModels)

    }

}