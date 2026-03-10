package com.example.shoppingapp.common

import androidx.lifecycle.LiveData
import co.touchlab.kermit.Message

sealed class ResultState<out T> {

     data class Success<T>(val data:T) : ResultState<T>()
    data class Error<T>(val message: String) : ResultState<T>()
    data object Loading : ResultState<Nothing>()


}