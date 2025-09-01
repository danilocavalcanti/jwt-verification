package controller

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class LoginControllerTest {

    @Test
    fun doLogin() {

        val controller = LoginController()

        assertEquals(controller.doLogin("Danilo", "123"), "ey22u382.28sxicjs8.sjxnv8aju2ofmsijxv8vna0as")
    }
}