package controller

import model.User
import org.example.controller.UserController
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import kotlin.test.Test

class UserControllerTest {

    private val userController = UserController()

    @Test
    fun testJwtVerification() {
        assertEquals(User(1, "Danilo"), userController.getUserDetails(1L, "ey22u382.28sxicjs8.sjxnv8aju2ofmsijxv8vna0as"))
        assertThrows(IllegalArgumentException::class.java) {
            userController.getUserDetails(1L, "invalidJwt")
        }
    }
}