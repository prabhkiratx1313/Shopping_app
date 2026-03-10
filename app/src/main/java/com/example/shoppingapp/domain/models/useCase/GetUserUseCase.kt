package com.example.shoppingapp.domain.models.useCase

import com.example.shoppingapp.common.ResultState
import com.example.shoppingapp.domain.models.ProductDataModels
import com.example.shoppingapp.domain.models.UserDataParent
import com.example.shoppingapp.domain.models.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserUseCase@Inject constructor(private val repo: Repo) {
    fun getUserById(uid : String) : Flow<ResultState<UserDataParent>> {
        return  repo.getuserById(uid)

    }
}