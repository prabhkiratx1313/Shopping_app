package com.example.shoppingapp.domain.models.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.models.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

//class GetSpecificCategoryItems @Inject constructor(private val repo: Repo) {
//    fun getSpecificCategoryItems() : Flow<ResultState<List<ProductDataModels>>> {
//        return  repo.getSpecificCategoryItems(categoryName = "" )
//
//    }
//}


class GetSpecificCategoryItems @Inject constructor(private val repo: Repo) {
    fun getSpecificCategoryItems(categoryName: String) = repo.getSpecificCategoryItems(categoryName)
}