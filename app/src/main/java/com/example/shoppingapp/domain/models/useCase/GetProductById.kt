package com.example.shoppingapp.domain.models.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.models.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductById @Inject constructor(private val repo: Repo) {
    fun getAProductById(productId :String) : Flow<ResultState<ProductDataModels>> {
        return  repo.getProductById(productId)

    }
}