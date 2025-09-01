package org.example

import controller.LoginController
import org.example.controller.UserController

fun main() {

    val loginController = LoginController()
    val userController = UserController()

    val jwt = loginController.doLogin("Danilo", "123")
    val userDetails = userController.getUserDetails(1L, jwt)

    print(userDetails.name)
}