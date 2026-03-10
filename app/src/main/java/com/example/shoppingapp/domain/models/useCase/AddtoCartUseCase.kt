package com.example.shoppingapp.domain.models.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.CartDataModels
import com.example.shoppingapp.domain.models.repo.Repo
import kotlinx.coroutines.flow.Flow

import javax.inject.Inject

class AddtoCartUseCase @Inject constructor(private val repo: Repo){

    fun addtoCart(cartDataModels: CartDataModels) : Flow<ResultState<String>> {
        return  repo.addToCart(cartDataModels)

    }




}