package service

import dao.UserDao

class LoginService {

    private val jwtService = JwtService()
    private val userDao = UserDao()

    fun doLogin(username: String, password: String): String {
        val validUser = userDao.checkCredentialsAndFindUser(username, password)

        val jwt = jwtService.signJwt(validUser)

        return jwt
    }
}