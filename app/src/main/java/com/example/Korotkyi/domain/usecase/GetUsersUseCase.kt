package com.example.Korotkyi.domain.usecase

import com.example.Korotkyi.domain.repository.UserRepository

class GetUsersUseCase(private val repo: UserRepository) {
    suspend operator fun invoke() = repo.getUsers()
}