package br.edu.fatec.tcc.guaranin.service.auth

import br.edu.fatec.tcc.guaranin.dto.auth.LoginRequestDTO
import br.edu.fatec.tcc.guaranin.dto.auth.LoginResponseDTO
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
import java.util.UUID
import java.time.LocalDateTime

@Service
class AuthService(
    private val usuarioRepository: UsuarioRepository,
    private val passwordEncoder: PasswordEncoder,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val tokenHashService: TokenHashService,
    private val jwtService: JwtService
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
                expiraEm = LocalDateTime.now().plusDays(15),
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
            expiraEm = 900L
        )
    }
    
    fun logoff() {}
}