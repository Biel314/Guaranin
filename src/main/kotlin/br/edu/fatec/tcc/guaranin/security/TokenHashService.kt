package br.edu.fatec.tcc.guaranin.security

import org.springframework.stereotype.Component
import java.security.MessageDigest

@Component
class TokenHashService {

    fun hashToken(
        token: String
    ): String {

        return MessageDigest
            .getInstance("SHA-256")
            .digest(token.toByteArray())
            .joinToString("") {
                "%02x".format(it)
            }
    }
}