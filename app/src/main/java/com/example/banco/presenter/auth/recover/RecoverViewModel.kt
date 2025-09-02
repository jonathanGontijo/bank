package com.example.banco.presenter.auth.login

import androidx.lifecycle.liveData
import com.example.banco.data.model.User
import com.example.banco.domain.auth.LoginUsecase
import com.example.banco.domain.auth.RegisterUsecase
import com.example.banco.util.StateView
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUsecase: LoginUsecase
) {
    fun login(email: String, password: String) = liveData(Dispatchers.IO) {
        try {
            emit(StateView.Loading())

            loginUsecase.invoke(email, password)

            emit(StateView.Sucess(null))

        }catch (ex: Exception){
            emit(StateView.Error(ex.message))
        }
    }
}