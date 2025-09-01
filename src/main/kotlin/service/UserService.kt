package org.example.service

import dao.UserDao
import model.User
import service.JwtService

class UserService {

    private val jwtService = JwtService()
    private val userDao = UserDao()

    fun getUserDetails(userId: Long, jwt: String): User {
        if (!jwtService.verifyJwt(jwt)) {
            throw IllegalArgumentException("Invalid JWT")
        }

        return userDao.findById(userId)
    }
}