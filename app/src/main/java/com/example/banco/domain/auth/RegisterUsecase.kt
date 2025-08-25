package com.example.banco.domain.auth

import com.example.banco.data.repository.auth.AuthFirebaseDataSourceImpl

class RegisterUsecase(
   private val authFirebaseDataSourceImpl: AuthFirebaseDataSourceImpl
) {
    suspend operator fun invoke(nome: String,email: String,phone: String,password: String
    ){
        return authFirebaseDataSourceImpl.register(nome, email, phone, password)
    }
}