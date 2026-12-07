package br.edu.fatec.tcc.guaranin.service.auth

import br.edu.fatec.tcc.guaranin.dto.auth.LoginRequestDTO
import br.edu.fatec.tcc.guaranin.dto.auth.LoginResponseDTO
import br.edu.fatec.tcc.guaranin.dto.auth.RefreshTokenRequestDTO
import br.edu.fatec.tcc.guaranin.dto.auth.RefreshTokenResponseDTO
import br.edu.fatec.tcc.guaranin.exception.security.CredenciaisInvalidasException
import br.edu.fatec.tcc.guaranin.exception.usuario.UsuarioNotFoundException
import br.edu.fatec.tcc.guaranin.repository.usuario.UsuarioRepository
import br.edu.fatec.tcc.guaranin.repository.refreshtoken.RefreshTokenRepository
import br.edu.fatec.tcc.guaranin.security.JwtService
import br.edu.fatec.tcc.guaranin.security.TokenHashService
import br.edu.fatec.tcc.guaranin.model.RefreshToken
import br.edu.fatec.tcc.guaranin.model.Usuario
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.beans.factory.annotation.Value
import java.util.UUID
import java.time.LocalDateTime

@Service
class AuthService(
    private val usuarioRepository: UsuarioRepository,
    private val passwordEncoder: PasswordEncoder,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val tokenHashService: TokenHashService,
    private val jwtService: JwtService,

    @Value("\${jwt.refreshTokenTimeoutDays}")
    private val refreshTokenTimeoutDays: Long,

    @Value("\${jwt.accessTokenTimeoutSeconds}")
    private val accessTokenTimeoutSeconds: Long
) {
    private fun validarSenha(usuario: Usuario, dto: LoginRequestDTO) {
        if (
            !passwordEncoder.matches(
                dto.password,
                usuario.password
            )
        ) {
            throw CredenciaisInvalidasException()
        }


    }

    private fun salvarRefreshToken(usuario: Usuario, refreshToken: String) {
        val hash =
            tokenHashService.hashToken(refreshToken)

        refreshTokenRepository.save(
            RefreshToken(
                usuario = usuario,
                idDispositivo = UUID.randomUUID(),
                hashToken = hash,
                criadoEm = LocalDateTime.now(),
                expiraEm = LocalDateTime.now().plusDays(refreshTokenTimeoutDays),
                revogadoEm = null
            )
        )
    }

    fun login(
        dto: LoginRequestDTO
    ): LoginResponseDTO {
        val usuario = usuarioRepository
            .findByEmail(dto.email)
            .orElseThrow {
                UsuarioNotFoundException()
            }

        validarSenha(usuario, dto)

        val accessToken =
            jwtService.gerarToken(usuario)

        val refreshToken =
            UUID.randomUUID().toString()

        salvarRefreshToken(usuario, refreshToken)

        return LoginResponseDTO(
            accessToken = accessToken,
            refreshToken = refreshToken,
            expiraEm = accessTokenTimeoutSeconds
        )
    }

    private fun verificarRefreshToken(refreshToken: RefreshToken) {

        if (
            refreshToken.revogadoEm != null
        ) {
            throw CredenciaisInvalidasException()
        }

        if (
            refreshToken.expiraEm.isBefore(
                LocalDateTime.now()
            )
        ) {
            throw CredenciaisInvalidasException()
        }

    }

    fun refresh(
        dto: RefreshTokenRequestDTO
    ): RefreshTokenResponseDTO {

        val hash =
            tokenHashService.hashToken(
                dto.refreshToken
            )

        val refreshToken = refreshTokenRepository.findByHashToken(hash)
            .orElseThrow { CredenciaisInvalidasException() }

        verificarRefreshToken(refreshToken)

        val accessToken =
            jwtService.gerarToken(
                refreshToken.usuario
            )


        return RefreshTokenResponseDTO(
            accessToken = accessToken,
            expiraEm = accessTokenTimeoutSeconds
        )
    }

    fun logout(
    dto: RefreshTokenRequestDTO
    ) {

        val hash =
            tokenHashService.hashToken(
                dto.refreshToken
            )

        val refreshToken =
            refreshTokenRepository
                .findByHashToken(hash)
                .orElseThrow {
                    CredenciaisInvalidasException()
                }

        verificarRefreshToken(
            refreshToken
        )

        refreshToken.revogadoEm =
            LocalDateTime.now()

        refreshTokenRepository.save(
            refreshToken
        )
    }
}