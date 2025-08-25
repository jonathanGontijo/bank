package com.example.banco.domain.auth

import com.example.banco.data.repository.auth.AuthFirebaseDataSourceImpl

class RecoverUsecase(
   private val authFirebaseDataSourceImpl: AuthFirebaseDataSourceImpl
) {
    suspend operator fun invoke(email: String){
        return authFirebaseDataSourceImpl.recover(email)
    }
}