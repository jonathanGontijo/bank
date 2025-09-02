package com.example.banco.data.repository.profile

import com.example.banco.data.model.User

interface ProfileRepository {

    suspend fun saveProfile(user: User)
}