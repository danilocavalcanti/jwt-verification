package service

import model.User

class JwtService {

    companion object {
        private const val PRIVATE_KEY = "pvtk"
        private const val PUBLIC_KEY = "pbck"
    }

    fun signJwt(user: User): String {
        val signedJwt = buildJwt(user, PRIVATE_KEY)
        return signedJwt
    }

    fun buildJwt(user: User, privateKey: String) : String {
        return "ey22u382.28sxicjs8.sjxnv8aju2ofmsijxv8vna0as"
    }

    fun verifyJwt(jwt: String): Boolean {
        if (jwt.isBlank()) return false
        return checkSignature(jwt)
    }

    private fun checkSignature(jwt: String): Boolean {
        return jwt == "ey22u382.28sxicjs8.sjxnv8aju2ofmsijxv8vna0as"
    }
}