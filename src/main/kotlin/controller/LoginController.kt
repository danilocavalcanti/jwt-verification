package controller

import service.LoginService

class LoginController {

    private val loginService = LoginService()

    fun doLogin(username: String, password: String): String {
        return loginService.doLogin(username, password)
    }
}