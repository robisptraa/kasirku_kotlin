package com.example.kasirku.domain.usecase

/**
 * UseCase for Login authentication with dummy cashier credentials.
 * Demo credentials: username="kasir", password="123456".
 */
class LoginUseCase {

    fun execute(username: String, password: String): Result<Boolean> {
        val trimmedUsername = username.trim()
        val trimmedPassword = password.trim()

        return if (trimmedUsername == "kasir" && trimmedPassword == "123456") {
            Result.success(true)
        } else {
            Result.failure(IllegalArgumentException("Username atau password salah"))
        }
    }
}
