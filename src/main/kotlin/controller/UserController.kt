package org.example.controller

import model.User
import org.example.service.UserService

class UserController {

    private val userService = UserService()

    fun getUserDetails(userId: Long, jwt: String): User {
        return userService.getUserDetails(userId, jwt)
    }
}