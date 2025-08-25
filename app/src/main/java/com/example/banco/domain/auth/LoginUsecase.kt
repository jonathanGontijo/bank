package com.example.banco.domain.auth

import com.example.banco.data.repository.auth.AuthFirebaseDataSourceImpl

class LoginUsecase(
   private val authFirebaseDataSourceImpl: AuthFirebaseDataSourceImpl
) {
    suspend operator fun invoke(email: String, password: String){
        return authFirebaseDataSourceImpl.login(email, password)
    }
}