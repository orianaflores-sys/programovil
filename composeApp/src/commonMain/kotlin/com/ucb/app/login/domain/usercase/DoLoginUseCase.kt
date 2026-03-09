package com.ucb.app.login.domain.usercase

import com.ucb.app.login.domain.model.LoginModel
import


class DoLoginUseCase(val repository: AuthenticationRepository) {
    suspend fun invoke (loginModel: LoginModel) {
        repository.doLogin(loginModel)
    }
}