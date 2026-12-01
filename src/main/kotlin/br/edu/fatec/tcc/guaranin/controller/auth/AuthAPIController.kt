package br.edu.fatec.tcc.guaranin.controller.auth

import br.edu.fatec.tcc.guaranin.dto.auth.LoginRequestDTO
import br.edu.fatec.tcc.guaranin.dto.auth.LoginResponseDTO
import br.edu.fatec.tcc.guaranin.service.auth.AuthService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import br.edu.fatec.tcc.guaranin.dto.ApiErrorDTO

@RestController
@RequestMapping("/api/v1/auth")
class AuthAPIController(
    private val authService: AuthService
) {
    @PostMapping("/login")
    @Operation(
        summary = "Realiza login com uma conta no sistema",
        description = "Faz o login do usuário e devolve um token temporário de sessão"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Login realizado com sucesso",
                content = [Content(schema = Schema(implementation = LoginResponseDTO::class))]
            ),
            ApiResponse(
                responseCode = "400",
                description = "Email ou senha invalidos",
                content = [Content(schema = Schema(implementation = ApiErrorDTO::class))]
            ),
            ApiResponse(
                responseCode = "404",
                description = "Usuario nao encontrado",
                content = [Content(schema = Schema(implementation = ApiErrorDTO::class))]
            ),
            ApiResponse(
                responseCode = "500",
                description = "Erro interno",
                content = [Content(schema = Schema(implementation = ApiErrorDTO::class))]
            )
        ]
    )
    fun login(
        @Valid
        @RequestBody dto: LoginRequestDTO
    ): LoginResponseDTO {
        return authService.login(dto)
    }
}