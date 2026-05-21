package com.example.Korotkyi.data.repository

import com.example.Korotkyi.domain.model.User
import com.example.Korotkyi.domain.repository.UserRepository
import kotlinx.coroutines.delay

class UserRepositoryImpl : UserRepository {

    private val users = listOf(
        User(1, "Назар", "nazar@gmail.com"),
        User(2, "коля", "kolya@gmail.com"),
        User(3, "Максим", "korotkyi@gmail.com")
    )

    override suspend fun getUsers(): List<User> {
        delay(1000)
        return users
    }

    override suspend fun getUserById(id: Int): User? {
        delay(500)
        return users.find { it.id == id }
    }
}