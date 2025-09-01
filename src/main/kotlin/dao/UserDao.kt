package dao

import model.User

class UserDao {

    companion object {
        private const val USER = "Danilo"
        private const val PASSWORD = "123"
    }

    fun checkCredentialsAndFindUser(username: String, password: String): User {
        val userId = getUserIdByCredentials(username, password)

        return userId?.let { findById(it) }
            ?: throw IllegalArgumentException("Invalid username or password")
    }

    fun findById(userId: Long): User {
        return if (userId == 1L) {
            User(1, "Danilo")
        } else {
            throw IllegalArgumentException("User does not exists")
        }
    }

    fun getUserIdByCredentials(username: String, password: String): Long? {
        if (username == USER && password == PASSWORD) {
            return 1
        }
        return null
    }

}