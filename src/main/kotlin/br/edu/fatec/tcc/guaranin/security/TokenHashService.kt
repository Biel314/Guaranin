package br.edu.fatec.tcc.guaranin.security

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

@Component
class TokenHashService {

    private val encoder = BCryptPasswordEncoder(12)

    fun hashToken(token: String): String {
        return encoder.encode(token)!!
    }

    fun verifyToken(rawToken: String, hashedToken: String): Boolean {
        return encoder.matches(rawToken, hashedToken)
    }
}
