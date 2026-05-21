package com.example.Korotkyi.domain.repository

import com.example.Korotkyi.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
    suspend fun getUserById(id: Int): User?
}