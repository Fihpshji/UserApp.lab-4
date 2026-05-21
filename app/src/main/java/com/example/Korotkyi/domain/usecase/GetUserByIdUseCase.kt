package com.example.Korotkyi.domain.usecase

import com.example.Korotkyi.domain.repository.UserRepository

class GetUserByIdUseCase(private val repo: UserRepository) {
    suspend operator fun invoke(id: Int) = repo.getUserById(id)
}