package br.edu.fatec.tcc.guaranin.security

import br.edu.fatec.tcc.guaranin.config.JwtConfig
import br.edu.fatec.tcc.guaranin.model.Usuario
import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.auth0.jwt.exceptions.JWTVerificationException
import com.auth0.jwt.interfaces.Claim
import org.springframework.stereotype.Service
import org.springframework.beans.factory.annotation.Value
import java.time.Instant
import java.util.*

@Service
class JwtService(
    private val jwtConfig: JwtConfig,
    @Value("\${jwt.accessTokenTimeoutSeconds}")
    private val accessTokenTimeoutSeconds: Long,

    @Value("\${jwt.issuer:guaranin-api}")
    private val issuer: String,

    @Value("\${jwt.audience:guaranin-client}")
    private val audience: String
) {
    private val algorithm = Algorithm.HMAC256(jwtConfig.secret)

    fun gerarToken(usuario: Usuario): String {
        val now = Instant.now()
        return JWT.create()
            .withIssuer(issuer)
            .withAudience(audience)
            .withSubject(usuario.id.toString())
            .withClaim("email", usuario.email)
            .withClaim("roles", usuario.perfis?.toList() as List<String>? ?: emptyList())
            .withIssuedAt(now)
            .withNotBefore(now)
            .withExpiresAt(now.plusSeconds(accessTokenTimeoutSeconds))
            .withJWTId(UUID.randomUUID().toString())
            .sign(algorithm)
    }

    fun validarToken(token: String): String? {
        return try {
            val verifier = JWT.require(algorithm)
                .withIssuer(issuer)
                .withAudience(audience)
                .build()

            val decodedJWT = verifier.verify(token)
            decodedJWT.subject
        } catch (e: JWTVerificationException) {
            null
        }
    }

    fun extrairAuthorities(token: String): List<String> {
        return try {
            val decodedJWT = JWT.decode(token)
            val claim: Claim = decodedJWT.getClaim("roles")
            if (claim.isNull || claim.isMissing) {
                emptyList()
            } else {
                claim.asList(String::class.java)
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
